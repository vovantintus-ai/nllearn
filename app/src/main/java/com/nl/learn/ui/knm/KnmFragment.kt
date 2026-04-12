package com.nl.learn.ui.knm

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.nl.learn.R
import com.nl.learn.databinding.FragmentKnmBinding

/**
 * KNM = Kennis van de Nederlandse Maatschappij
 * Знание нидерландского общества — часть экзамена inburgering
 */
class KnmFragment : Fragment() {

    private var _binding: FragmentKnmBinding? = null
    private val binding get() = _binding!!

    private var currentQ = 0
    private var score = 0
    private var answered = false

    private val questions = listOf(
        Q("Welk nummer bel je bij een noodgeval?",
            "Какой номер набирают при чрезвычайной ситуации?",
            listOf("112", "113", "911", "110"), 0),
        Q("Wat is de hoofdstad van Nederland?",
            "Что является столицей Нидерландов?",
            listOf("Rotterdam", "Utrecht", "Amsterdam", "Den Haag"), 2),
        Q("Op welke dag is Koningsdag?",
            "На какой день приходится День короля?",
            listOf("5 december", "27 april", "5 mei", "25 december"), 1),
        Q("Wat is de munteenheid in Nederland?",
            "Какая валюта используется в Нидерландах?",
            listOf("Frank", "Pond", "Euro", "Dollar"), 2),
        Q("Welk document heb je nodig om in Nederland te werken?",
            "Какой документ нужен для работы в Нидерландах?",
            listOf("Paspoort", "BSN-nummer", "Rijbewijs", "Diploma"), 1),
        Q("Hoe heet de premier van Nederland?",
            "Wie is de baas van de Nederlandse regering?",
            listOf("De Koning", "De Minister-President", "De Burgemeester", "De President"), 1),
        Q("Wat is de AOW?",
            "Что такое AOW?",
            listOf("Een belasting", "Staatspension", "Een verzekering", "Een uitkering voor zieken"), 1),
        Q("Welke taal spreekt men in Nederland?",
            "На каком языке говорят в Нидерландах?",
            listOf("Vlaams", "Duits", "Engels", "Nederlands"), 3),
        Q("Wat is een BSN?",
            "Что такое BSN?",
            listOf("Een banknummer", "Een burgerservicenummer", "Een belastingformulier", "Een rijbewijsnummer"), 1),
        Q("Hoe oud moet je zijn om te mogen stemmen?",
            "С какого возраста можно голосовать в Нидерландах?",
            listOf("16 jaar", "18 jaar", "21 jaar", "25 jaar"), 1),
        Q("Wat is de zorgverzekering?",
            "Что такое zorgverzekering?",
            listOf("Een tandartsverzekering", "Een verplichte ziektekostenverzekering", "Een levensverzekering", "Een autoverzekering"), 1),
        Q("Welk symbool staat op de Nederlandse vlag?",
            "Какие цвета на нидерландском флаге?",
            listOf("Blauw-wit-groen", "Rood-wit-blauw", "Oranje-wit-blauw", "Geel-rood-zwart"), 1),
        Q("Wat is Sinterklaas?",
            "Когда празднуют Синтерклас?",
            listOf("25 december", "31 december", "5 december", "1 januari"), 2),
        Q("Wat is de Tweede Kamer?",
            "Что такое Tweede Kamer?",
            listOf("Een televisiekanaal", "Het lagerhuis van het parlement", "Een museum", "Een rechtbank"), 1),
        Q("Welke organisatie helpt je bij het vinden van werk?",
            "Какая организация помогает найти работу?",
            listOf("Belastingdienst", "UWV", "Gemeente", "Politie"), 1),
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentKnmBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        showQuestion()
    }

    private fun showQuestion() {
        if (currentQ >= questions.size) {
            showResult()
            return
        }
        answered = false
        val q = questions[currentQ]
        _binding?.apply {
            tvQuestion.text = q.dutch
            tvQuestionRu.text = q.russian
            tvProgress.text = "${currentQ + 1} / ${questions.size}  ✅ $score"

            val buttons = listOf(btnA, btnB, btnC, btnD)
            buttons.forEachIndexed { i, btn ->
                btn.text = q.options[i]
                btn.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.surface_variant))
                btn.setTextColor(ContextCompat.getColor(requireContext(), R.color.on_surface))
                btn.isEnabled = true
                btn.setOnClickListener { checkAnswer(i, q, buttons) }
            }
        }
    }

    private fun checkAnswer(chosen: Int, q: Q, buttons: List<TextView>) {
        if (answered) return
        answered = true
        val correct = q.correctIndex

        if (chosen == correct) {
            score++
            buttons[chosen].setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.correct_green))
        } else {
            buttons[chosen].setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.wrong_red))
            buttons[correct].setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.correct_green))
        }

        binding.root.postDelayed({
            currentQ++
            showQuestion()
        }, 1800)
    }

    private fun showResult() {
        _binding?.apply {
            layoutQuestion.visibility = View.GONE
            layoutResult.visibility = View.VISIBLE
            val percent = (score * 100) / questions.size
            tvResult.text = "Результат: $score / ${questions.size}\n$percent%"
            tvResultMsg.text = when {
                percent >= 80 -> "🎉 Отлично! Ты готов к экзамену!"
                percent >= 60 -> "👍 Хорошо! Ещё немного практики."
                else -> "📚 Нужно больше учиться. Не сдавайся!"
            }
            btnRestart.setOnClickListener {
                currentQ = 0
                score = 0
                layoutQuestion.visibility = View.VISIBLE
                layoutResult.visibility = View.GONE
                showQuestion()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    data class Q(val dutch: String, val russian: String, val options: List<String>, val correctIndex: Int)
}
