package com.nl.learn.ui.dialogue

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.nl.learn.databinding.FragmentDialogueBinding
import java.util.Locale

class DialogueFragment : Fragment() {

    private var _binding: FragmentDialogueBinding? = null
    private val binding get() = _binding!!
    private var tts: TextToSpeech? = null

    // Диалоги для подготовки к inburgering
    private val dialogues = listOf(
        Dialogue("В супермаркете", listOf(
            Line("Klant", "Goedemiddag! Hoeveel kost dit brood?", "Добрый день! Сколько стоит этот хлеб?"),
            Line("Verkoper", "Goedemiddag! Dat is 2,50 euro.", "Добрый день! Это 2,50 евро."),
            Line("Klant", "En de melk?", "А молоко?"),
            Line("Verkoper", "De melk is 1,20 euro per liter.", "Молоко 1,20 евро за литр."),
            Line("Klant", "Oké, ik neem één brood en twee liter melk.", "Хорошо, я возьму один хлеб и два литра молока."),
            Line("Verkoper", "Dat is 4,90 euro. Betaalt u met pin?", "Это 4,90 евро. Платите картой?"),
            Line("Klant", "Ja, ik pin.", "Да, плачу картой."),
            Line("Verkoper", "Dank u wel! Fijne dag!", "Спасибо! Хорошего дня!"),
        )),
        Dialogue("У врача", listOf(
            Line("Dokter", "Goedemorgen! Wat is er aan de hand?", "Доброе утро! В чём проблема?"),
            Line("Patiënt", "Goedemorgen dokter. Ik heb al drie dagen hoofdpijn en koorts.", "Доброе утро, доктор. У меня уже три дня болит голова и жар."),
            Line("Dokter", "Hoe hoog is uw koorts?", "Какая у вас температура?"),
            Line("Patiënt", "38,5 graden.", "38,5 градуса."),
            Line("Dokter", "Heeft u ook keelpijn of hoest?", "У вас также болит горло или кашель?"),
            Line("Patiënt", "Ja, ik heb ook keelpijn.", "Да, горло тоже болит."),
            Line("Dokter", "Ik schrijf een recept voor u. Rust veel en drink veel water.", "Я выпишу вам рецепт. Много отдыхайте и пейте воду."),
            Line("Patiënt", "Dank u wel, dokter.", "Спасибо, доктор."),
        )),
        Dialogue("В муниципалитете", listOf(
            Line("Ambtenaar", "Goedemiddag, kan ik u helpen?", "Добрый день, могу я вам помочь?"),
            Line("Burger", "Ja, ik wil me inschrijven in de gemeente.", "Да, я хочу зарегистрироваться в муниципалитете."),
            Line("Ambtenaar", "Heeft u een paspoort of identiteitskaart?", "У вас есть паспорт или удостоверение личности?"),
            Line("Burger", "Ja, hier is mijn paspoort.", "Да, вот мой паспорт."),
            Line("Ambtenaar", "En uw adres in Nederland?", "И ваш адрес в Нидерландах?"),
            Line("Burger", "Ik woon op de Kerkstraat 15 in Utrecht.", "Я живу на Кирхштраат 15 в Утрехте."),
            Line("Ambtenaar", "Goed. Ik registreer u. Uw BSN-nummer krijgt u per post.", "Хорошо. Я вас регистрирую. Ваш номер BSN придёт по почте."),
            Line("Burger", "Hoelang duurt dat?", "Как долго это займёт?"),
            Line("Ambtenaar", "Ongeveer twee weken.", "Примерно две недели."),
        )),
        Dialogue("В автобусе", listOf(
            Line("Passagier", "Goedemorgen! Rijdt deze bus naar het centrum?", "Доброе утро! Этот автобус едет в центр?"),
            Line("Chauffeur", "Ja, deze bus rijdt naar het Centraal Station.", "Да, этот автобус едет на Центральный вокзал."),
            Line("Passagier", "Hoeveel haltes is dat?", "Сколько остановок?"),
            Line("Chauffeur", "Zes haltes. Twaalf minuten.", "Шесть остановок. Двенадцать минут."),
            Line("Passagier", "Mag ik betalen met de ov-chipkaart?", "Могу я заплатить картой OV?"),
            Line("Chauffeur", "Ja, check in bij het apparaat.", "Да, отметьтесь у аппарата."),
            Line("Passagier", "Dank je wel!", "Спасибо!"),
        )),
        Dialogue("На работе — первый день", listOf(
            Line("Manager", "Welkom! Jij bent de nieuwe medewerker?", "Добро пожаловать! Ты новый сотрудник?"),
            Line("Werknemer", "Ja, ik ben Anna. Aangenaam.", "Да, я Анна. Приятно познакомиться."),
            Line("Manager", "Fijn! Wat is je ervaring?", "Отлично! Какой у тебя опыт?"),
            Line("Werknemer", "Ik heb vijf jaar ervaring in de horeca.", "У меня пять лет опыта в общепите."),
            Line("Manager", "Spreek je Nederlands?", "Ты говоришь по-нидерландски?"),
            Line("Werknemer", "Een beetje. Ik leer nog.", "Немного. Я ещё учусь."),
            Line("Manager", "Geen probleem. We helpen je.", "Нет проблем. Мы тебе поможем."),
        )),
        Dialogue("Арендуем квартиру", listOf(
            Line("Verhuurder", "Hallo! U belt over het appartement?", "Привет! Вы звоните насчёт квартиры?"),
            Line("Huurder", "Ja. Hoeveel is de huur per maand?", "Да. Сколько аренда в месяц?"),
            Line("Verhuurder", "Achthonderd euro per maand, exclusief gas en licht.", "Восемьсот евро в месяц, без газа и света."),
            Line("Huurder", "Is het gemeubileerd?", "Меблировано?"),
            Line("Verhuurder", "Nee, het is leeg. Maar het is goed onderhouden.", "Нет, пустая. Но в хорошем состоянии."),
            Line("Huurder", "Mag ik het appartement bezichtigen?", "Можно посмотреть квартиру?"),
            Line("Verhuurder", "Ja, morgen om drie uur?", "Да, завтра в три часа?"),
            Line("Huurder", "Dat is goed. Tot morgen!", "Хорошо. До завтра!"),
        )),
    )

    private var currentDialogue: Dialogue? = null
    private var lineIndex = 0

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDialogueBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        tts = TextToSpeech(requireContext()) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale("nl", "NL")
                tts?.setSpeechRate(0.8f)
            }
        }
        showDialogueList()
    }

    private fun showDialogueList() {
        binding.layoutList.visibility = View.VISIBLE
        binding.layoutDialogue.visibility = View.GONE

        val names = dialogues.map { it.title }.toTypedArray()
        binding.tvSelectTitle.text = "Выбери диалог для практики:"

        val adapter = android.widget.ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, names)
        binding.listDialogues.adapter = adapter
        binding.listDialogues.setOnItemClickListener { _, _, position, _ ->
            startDialogue(dialogues[position])
        }
    }

    private fun startDialogue(dialogue: Dialogue) {
        currentDialogue = dialogue
        lineIndex = 0
        binding.layoutList.visibility = View.GONE
        binding.layoutDialogue.visibility = View.VISIBLE
        binding.tvDialogueTitle.text = dialogue.title
        showLine()
    }

    private fun showLine() {
        val d = currentDialogue ?: return
        if (lineIndex >= d.lines.size) {
            binding.tvSpeaker.text = "✅ Диалог закончен!"
            binding.tvNl.text = "Molodets! Хорошая работа!"
            binding.tvRu.text = ""
            binding.btnNext.text = "Другой диалог"
            binding.btnNext.setOnClickListener { showDialogueList() }
            return
        }

        val line = d.lines[lineIndex]
        binding.tvSpeaker.text = line.speaker
        binding.tvNl.text = line.dutch
        binding.tvRu.text = line.russian
        tts?.speak(line.dutch, TextToSpeech.QUEUE_FLUSH, null, null)

        binding.btnNext.text = "Дальше →"
        binding.btnNext.setOnClickListener {
            lineIndex++
            showLine()
        }
        binding.btnRepeatLine.setOnClickListener {
            tts?.speak(line.dutch, TextToSpeech.QUEUE_FLUSH, null, null)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        tts?.shutdown()
        _binding = null
    }

    data class Dialogue(val title: String, val lines: List<Line>)
    data class Line(val speaker: String, val dutch: String, val russian: String)
}
