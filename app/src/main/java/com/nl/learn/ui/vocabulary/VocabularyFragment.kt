package com.nl.learn.ui.vocabulary

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nl.learn.R
import com.nl.learn.data.db.AppDatabase
import com.nl.learn.data.db.WordEntity
import com.nl.learn.databinding.FragmentVocabularyBinding
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale

class VocabularyFragment : Fragment() {

    private var _binding: FragmentVocabularyBinding? = null
    private val binding get() = _binding!!
    private var tts: TextToSpeech? = null
    private var searchJob: Job? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentVocabularyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tts = TextToSpeech(requireContext()) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale("nl", "NL")
                tts?.setSpeechRate(0.85f)
            }
        }

        val adapter = WordAdapter { word ->
            tts?.speak(word.dutch, TextToSpeech.QUEUE_FLUSH, null, null)
        }

        binding.rvWords.layoutManager = LinearLayoutManager(requireContext())
        binding.rvWords.adapter = adapter

        // Загружаем все слова
        lifecycleScope.launch {
            val db = AppDatabase.get(requireContext())
            db.wordDao().observeAll().collect { words ->
                adapter.submitList(words)
                _binding?.tvCount?.text = "${words.size} слов"
            }
        }

        // Поиск
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false
            override fun onQueryTextChange(newText: String?): Boolean {
                searchJob?.cancel()
                searchJob = lifecycleScope.launch {
                    delay(300)
                    val db = AppDatabase.get(requireContext())
                    val results = if (newText.isNullOrBlank()) {
                        db.wordDao().getNewWords(limit = 200)
                    } else {
                        db.wordDao().search(newText)
                    }
                    adapter.submitList(results)
                }
                return true
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        tts?.shutdown()
        _binding = null
    }

    // ─── АДАПТЕР ──────────────────────────────────────────────
    class WordAdapter(
        private val onSpeak: (WordEntity) -> Unit
    ) : RecyclerView.Adapter<WordAdapter.VH>() {

        private var items: List<WordEntity> = emptyList()

        fun submitList(list: List<WordEntity>) {
            items = list
            notifyDataSetChanged()
        }

        override fun getItemCount() = items.size

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_word, parent, false)
            return VH(view)
        }

        override fun onBindViewHolder(holder: VH, position: Int) {
            holder.bind(items[position], onSpeak)
        }

        class VH(view: View) : RecyclerView.ViewHolder(view) {
            private val tvDutch: TextView = view.findViewById(R.id.tvDutch)
            private val tvRussian: TextView = view.findViewById(R.id.tvRussian)
            private val tvTopic: TextView = view.findViewById(R.id.tvTopic)
            private val tvLevel: TextView = view.findViewById(R.id.tvLevel)

            fun bind(word: WordEntity, onSpeak: (WordEntity) -> Unit) {
                tvDutch.text = word.dutch
                tvRussian.text = word.russian
                tvTopic.text = word.topic
                tvLevel.text = word.level
                itemView.setOnClickListener { onSpeak(word) }
            }
        }
    }
}
