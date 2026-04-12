package com.nl.learn.ui.gosha

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nl.learn.data.prefs.UserPrefs
import com.nl.learn.databinding.FragmentGoshaBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException

data class ChatMessage(val text: String, val isUser: Boolean)

class GoshaFragment : Fragment() {

    private var _binding: FragmentGoshaBinding? = null
    private val binding get() = _binding!!

    private val messages = mutableListOf<ChatMessage>()
    private lateinit var adapter: ChatAdapter
    private val history = JSONArray()

    private val client = OkHttpClient()

    // Set your Groq API key in UserPrefs or environment
    private val GROQ_API_KEY = ""  // TODO: load from BuildConfig or UserPrefs
    private val GROQ_URL = "https://api.groq.com/openai/v1/chat/completions"
    private val MODEL = "llama-3.3-70b-versatile"

    private val SYSTEM_PROMPT_RU = """Ты — Гоша, умный учитель нидерландского языка. Ты помогаешь учить нидерландский язык.

ЯЗЫК ОТВЕТОВ:
- Всегда отвечай на РУССКОМ языке — это главное правило
- Нидерландские слова, фразы и примеры пиши на нидерландском, но объяснение ВСЕГДА на русском
- Если пользователь пишет на украинском — отвечай на украинском

КАК ТЫ УЧИШЬ:
- Объясняй слова и грамматику понятно и просто
- Всегда давай примеры предложений на нидерландском с переводом на русский
- Объясняй правила de/het, порядок слов, спряжение глаголов
- Помогаешь готовиться к Inburgeringsexamen (уровень A2) и KNM
- Исправляй ошибки мягко, объясняй почему так правильно
- Если спрашивают слово — дай перевод + произношение + пример

ФОРМАТ ОТВЕТА (для слов):
🇳🇱 [нидерландское слово]
🇷🇺 [перевод на русский]
📢 Произношение: [как читается]
📝 Пример: [нидерландское предложение]
💬 Перевод: [перевод примера]

Будь терпеливым, поддерживающим и мотивирующим учителем."""

    private val SYSTEM_PROMPT_EN = """You are Gosha, an intelligent Dutch language teacher. You help people learn Dutch.

RESPONSE LANGUAGE:
- Always respond in ENGLISH — this is the main rule
- Dutch words, phrases and examples should be in Dutch, but explanations ALWAYS in English

HOW YOU TEACH:
- Explain words and grammar clearly and simply
- Always provide example sentences in Dutch with English translation
- Explain de/het rules, word order, verb conjugation
- Help prepare for Inburgeringsexamen (level A2) and KNM
- Correct mistakes gently, explain why the correct form is right
- If asked about a word — give translation + pronunciation + example

RESPONSE FORMAT (for words):
🇳🇱 [Dutch word]
🇬🇧 [English translation]
📢 Pronunciation: [how it's pronounced]
📝 Example: [Dutch sentence]
💬 Translation: [English translation of example]

Be a patient, supportive and motivating teacher."""

    private val SYSTEM_PROMPT get() =
        if (UserPrefs(requireContext()).language == "en") SYSTEM_PROMPT_EN else SYSTEM_PROMPT_RU

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentGoshaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ChatAdapter(messages)
        binding.rvMessages.layoutManager = LinearLayoutManager(requireContext()).apply {
            stackFromEnd = true
        }
        binding.rvMessages.adapter = adapter

        binding.toolbar.setNavigationOnClickListener { findNavController().navigateUp() }

        // Приветствие
        val isEn = UserPrefs(requireContext()).language == "en"
        addMessage(ChatMessage(
            if (isEn) {
                "Hi! 👋 I'm Gosha — your Dutch language teacher.\n\n" +
                "Ask me about any Dutch words, grammar, the Inburgering exam or KNM.\n\n" +
                "For example:\n" +
                "• What does «gezellig» mean?\n" +
                "• When to use de vs het?\n" +
                "• How to say «I live in Rotterdam»?"
            } else {
                "Привет! 👋 Я Гоша — твой учитель нидерландского.\n\n" +
                "Спрашивай про любые нидерландские слова, грамматику, экзамен Inburgering или KNM.\n\n" +
                "Например:\n" +
                "• Что значит «gezellig»?\n" +
                "• Когда писать de, а когда het?\n" +
                "• Как сказать «Я живу в Роттердаме»?"
            },
            isUser = false
        ))

        binding.btnSend.setOnClickListener { sendMessage() }
        binding.etMessage.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEND) {
                sendMessage(); true
            } else false
        }
    }

    private fun sendMessage() {
        val text = binding.etMessage.text?.toString()?.trim() ?: return
        if (text.isEmpty()) return

        binding.etMessage.text?.clear()
        addMessage(ChatMessage(text, isUser = true))
        binding.layoutTyping.isVisible = true
        binding.btnSend.isEnabled = false

        // Добавить в историю
        history.put(JSONObject().apply {
            put("role", "user")
            put("content", text)
        })

        viewLifecycleOwner.lifecycleScope.launch {
            val reply = withContext(Dispatchers.IO) { callGroq() }
            binding.layoutTyping.isVisible = false
            binding.btnSend.isEnabled = true

            if (reply != null) {
                history.put(JSONObject().apply {
                    put("role", "assistant")
                    put("content", reply)
                })
                addMessage(ChatMessage(reply, isUser = false))
            } else {
                addMessage(ChatMessage("❌ Нет ответа. Проверь интернет.", isUser = false))
            }
        }
    }

    private fun callGroq(): String? {
        val messagesArray = JSONArray().apply {
            put(JSONObject().apply {
                put("role", "system")
                put("content", SYSTEM_PROMPT)
            })
            for (i in 0 until history.length()) {
                put(history.getJSONObject(i))
            }
        }

        val body = JSONObject().apply {
            put("model", MODEL)
            put("messages", messagesArray)
            put("max_tokens", 1024)
            put("temperature", 0.7)
        }.toString()

        val request = Request.Builder()
            .url(GROQ_URL)
            .post(body.toRequestBody("application/json".toMediaType()))
            .addHeader("Authorization", "Bearer $GROQ_API_KEY")
            .build()

        return try {
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return null
                val json = JSONObject(response.body!!.string())
                json.getJSONArray("choices")
                    .getJSONObject(0)
                    .getJSONObject("message")
                    .getString("content")
                    .trim()
            }
        } catch (e: IOException) {
            null
        }
    }

    private fun addMessage(msg: ChatMessage) {
        messages.add(msg)
        adapter.notifyItemInserted(messages.size - 1)
        binding.rvMessages.scrollToPosition(messages.size - 1)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

// ─── Adapter ───────────────────────────────────────────────────

class ChatAdapter(private val items: List<ChatMessage>) :
    RecyclerView.Adapter<ChatAdapter.VH>() {

    inner class VH(val root: LinearLayout, val tv: TextView) : RecyclerView.ViewHolder(root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val inflater = LayoutInflater.from(parent.context)
        val view = inflater.inflate(com.nl.learn.R.layout.item_chat_message, parent, false)
        return VH(
            view.findViewById(com.nl.learn.R.id.layoutRoot),
            view.findViewById(com.nl.learn.R.id.tvMessage)
        )
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val msg = items[position]
        holder.tv.text = msg.text

        if (msg.isUser) {
            holder.root.gravity = android.view.Gravity.END
            holder.tv.setBackgroundResource(com.nl.learn.R.drawable.bg_bubble_user)
            holder.tv.setTextColor(android.graphics.Color.WHITE)
        } else {
            holder.root.gravity = android.view.Gravity.START
            holder.tv.setBackgroundResource(com.nl.learn.R.drawable.bg_bubble_gosha)
            holder.tv.setTextColor(
                holder.root.context.getColor(com.nl.learn.R.color.on_surface)
            )
        }
    }

    override fun getItemCount() = items.size
}
