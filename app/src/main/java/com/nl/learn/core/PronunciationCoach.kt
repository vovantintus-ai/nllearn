package com.nl.learn.core

import android.graphics.Color
import android.text.SpannableStringBuilder
import android.text.style.BackgroundColorSpan
import android.text.style.ForegroundColorSpan

/**
 * Pronunciation coach — analyses what the user said vs target Dutch word,
 * gives detailed feedback and tips for Russian/English speakers.
 */
object PronunciationCoach {

    data class Feedback(
        val score: Int,
        val heard: String,
        val target: String,
        val scoreEmoji: String,
        val mainMessage: String,
        val detailLine: String,       // "Ты сказал: X | Надо: Y"
        val tips: List<String>,       // pronunciation tips
        val isPerfect: Boolean
    )

    // ── Tips database ──────────────────────────────────────────────────────────

    private val TIPS_RU = mapOf(
        "ij" to "🔤 'ij'/'ei' = звук 'эй' — как восклицание 'Эй!'",
        "ei" to "🔤 'ij'/'ei' = звук 'эй' — как восклицание 'Эй!'",
        "oe" to "🔤 'oe' = русское 'у' — goedemorgen = 'худемóрхен'",
        "eu" to "🔤 'eu' = между 'е' и 'ё', губы вперёд как при 'у'",
        "ui" to "🔤 'ui' = сложный звук 'ёэ', округли губы и скажи 'ы'",
        "ou" to "🔤 'ou'/'au' = звук 'ав' — houd = 'хавд'",
        "au" to "🔤 'ou'/'au' = звук 'ав' — auto = 'авто'",
        "ie" to "🔤 'ie' = долгое 'и:' — niet = 'нит'",
        "aa" to "🔤 'aa' = долгое открытое 'а:' — тяни звук дольше",
        "ee" to "🔤 'ee' = долгое 'е:' — meer = 'мер' (длинное е)",
        "oo" to "🔤 'oo' = долгое 'о:' — boot = 'бот' (длинное о)",
        "uu" to "🔤 'uu' = долгое 'ю:' — губы вперёд трубочкой",
        "sch" to "🔤 'sch' = два звука 'сх' — school = 'схол'",
        "tje" to "🔤 '-tje' (уменьш.) = '-чe' — beetje = 'бейче'",
        "ch"  to "🔤 'ch' = горловое 'х', сильнее чем в 'хорошо'",
        "ng"  to "🔤 'ng' = носовое 'нг' — звук из горла, как в 'танго'",
        "nk"  to "🔤 'nk' = 'нк', оба звука — denk = 'дэнк'",
        "g"   to "🗣 'g' = горловое 'Х', НЕ как русское 'Г'! Звук из горла.",
        "w"   to "🗣 'w' = русское 'В' — water = 'ватер'",
        "v"   to "🗣 'v' = между 'ф' и 'в' — van = 'ван'",
        "r"   to "🗣 'r' = можно горловое (как по-французски) или раскатистое",
        "j"   to "🗣 'j' = русское 'Й' — ja = 'йа'",
    )

    private val TIPS_EN = mapOf(
        "ij" to "🔤 'ij'/'ei' = 'ay' sound — like 'say', 'day'",
        "ei" to "🔤 'ij'/'ei' = 'ay' sound — like 'say', 'day'",
        "oe" to "🔤 'oe' = 'oo' like in 'boot' — goedemorgen = 'khoo-de-mor-khen'",
        "eu" to "🔤 'eu' = French 'eu', round lips while saying 'e'",
        "ui" to "🔤 'ui' = hard sound, like 'ow' with very rounded lips",
        "ou" to "🔤 'ou'/'au' = 'ow' like in 'now'",
        "au" to "🔤 'ou'/'au' = 'ow' like in 'cow'",
        "ie" to "🔤 'ie' = long 'ee' — niet = 'neet'",
        "aa" to "🔤 'aa' = long open 'a:' — hold it longer",
        "ee" to "🔤 'ee' = long 'ay' — meer = 'mare'",
        "oo" to "🔤 'oo' = long 'oh' — boot = 'boat'",
        "uu" to "🔤 'uu' = long 'ew' — lips rounded forward",
        "sch" to "🔤 'sch' = 'skh' — both sounds together",
        "tje" to "🔤 '-tje' = '-che' — beetje = 'bay-che'",
        "ch"  to "🔤 'ch' = guttural 'kh' from the back of throat",
        "ng"  to "🔤 'ng' = nasal sound like in 'sing'",
        "nk"  to "🔤 'nk' = both sounds — denk = 'denk'",
        "g"   to "🗣 'g' = guttural 'kh', NOT like English 'g'! From the throat.",
        "w"   to "🗣 'w' = like English 'v' — water = 'vater'",
        "v"   to "🗣 'v' = between 'f' and 'v'",
        "r"   to "🗣 'r' = guttural (French-like) or trilled",
        "j"   to "🗣 'j' = 'y' sound — ja = 'ya'",
    )

    // ── Main analysis ──────────────────────────────────────────────────────────

    fun analyze(heard: String, target: String, isEn: Boolean): Feedback {
        val h = heard.lowercase().trim()
        val t = target.lowercase().trim()
        val score = DutchPhonetics.similarity(h, t)

        val scoreEmoji = when {
            score >= 90 -> "🎉"
            score >= 75 -> "👍"
            score >= 55 -> "🙂"
            score >= 35 -> "💪"
            else        -> "🎧"
        }

        val mainMessage = if (isEn) {
            when {
                score >= 90 -> "Perfect! Keep it up!"
                score >= 75 -> "Almost perfect! Small details below."
                score >= 55 -> "Good try! Focus on the tips."
                score >= 35 -> "Keep practising! Listen and repeat."
                else        -> "First listen carefully, then try again."
            }
        } else {
            when {
                score >= 90 -> "Отлично! Так держать!"
                score >= 75 -> "Почти идеально! Мелкие детали ниже."
                score >= 55 -> "Неплохо! Обрати внимание на подсказки."
                score >= 35 -> "Тренируйся! Послушай и повтори."
                else        -> "Сначала послушай внимательно, потом повторяй."
            }
        }

        val detailLine = if (h == t) {
            if (isEn) "✅ Exact match!" else "✅ Точное совпадение!"
        } else {
            val heardLabel = if (isEn) "Heard" else "Слышу"
            val needLabel  = if (isEn) "Need"  else "Нужно"
            "$heardLabel: «$h»\n$needLabel:  «$t»"
        }

        val tips = buildTips(t, h, isEn)

        return Feedback(
            score = score,
            heard = h,
            target = t,
            scoreEmoji = scoreEmoji,
            mainMessage = mainMessage,
            detailLine = detailLine,
            tips = tips,
            isPerfect = score >= 90
        )
    }

    // ── Build tips ─────────────────────────────────────────────────────────────

    private fun buildTips(target: String, heard: String, isEn: Boolean): List<String> {
        val t = target.lowercase()
        val db = if (isEn) TIPS_EN else TIPS_RU
        val result = mutableListOf<String>()

        // Ordered by priority (longer patterns first)
        val priority = listOf(
            "sch","tje","ij","ei","oe","eu","ui","ou","au","ie",
            "aa","ee","oo","uu","ng","nk","ch","g","w","v","r","j"
        )

        priority.forEach { pattern ->
            if (t.contains(pattern) && db.containsKey(pattern)) {
                val tip = db[pattern]!!
                if (!result.contains(tip)) result.add(tip)
            }
        }

        // Double consonants
        val doubled = Regex("([bcdfghjklmnpqrstvwxyz])\\1").find(t)
        if (doubled != null) {
            val tip = if (isEn)
                "⏱ Double '${doubled.value[0]}' — hold the consonant a bit longer"
            else
                "⏱ Двойная '${doubled.value[0]}' — произноси согласную чуть дольше"
            if (!result.contains(tip)) result.add(tip)
        }

        // If heard ≈ target but wrong stress (hard to detect, give generic stress tip)
        if (result.isEmpty() && heard.isNotBlank() && heard != target) {
            result.add(
                if (isEn) "🎵 Try different stress — Dutch often stresses the first syllable"
                else "🎵 Попробуй другое ударение — нидерландский обычно ударяет первый слог"
            )
        }

        return result.take(3)
    }

    // ── Colored diff for SpannableString ──────────────────────────────────────

    fun buildColoredDiff(heard: String, target: String): Pair<SpannableStringBuilder, SpannableStringBuilder> {
        val h = heard.lowercase().trim()
        val t = target.lowercase().trim()

        // Levenshtein alignment
        val m = h.length; val n = t.length
        val dp = Array(m + 1) { IntArray(n + 1) }
        for (i in 0..m) dp[i][0] = i
        for (j in 0..n) dp[0][j] = j
        for (i in 1..m) for (j in 1..n) {
            dp[i][j] = if (h[i-1] == t[j-1]) dp[i-1][j-1]
            else 1 + minOf(dp[i-1][j], dp[i][j-1], dp[i-1][j-1])
        }

        // Trace back alignment
        val hAlign = mutableListOf<Char?>()
        val tAlign = mutableListOf<Char?>()
        var i = m; var j = n
        while (i > 0 || j > 0) {
            when {
                i > 0 && j > 0 && h[i-1] == t[j-1] -> { hAlign.add(0, h[i-1]); tAlign.add(0, t[j-1]); i--; j-- }
                i > 0 && j > 0 && dp[i][j] == dp[i-1][j-1] + 1 -> { hAlign.add(0, h[i-1]); tAlign.add(0, t[j-1]); i--; j-- }
                j > 0 && (i == 0 || dp[i][j] == dp[i][j-1] + 1) -> { hAlign.add(0, null); tAlign.add(0, t[j-1]); j-- }
                else -> { hAlign.add(0, h[i-1]); tAlign.add(0, null); i-- }
            }
        }

        val hSpan = SpannableStringBuilder()
        val tSpan = SpannableStringBuilder()
        val GREEN = Color.parseColor("#4CAF50")
        val RED   = Color.parseColor("#F44336")
        val GRAY  = Color.parseColor("#9E9E9E")

        for (k in hAlign.indices) {
            val hc = hAlign[k]
            val tc = tAlign[k]
            when {
                hc != null && tc != null && hc == tc -> {
                    val pos = hSpan.length
                    hSpan.append(hc); hSpan.setSpan(ForegroundColorSpan(GREEN), pos, pos+1, 0)
                    val pos2 = tSpan.length
                    tSpan.append(tc); tSpan.setSpan(ForegroundColorSpan(GREEN), pos2, pos2+1, 0)
                }
                hc != null && tc != null -> {
                    val pos = hSpan.length
                    hSpan.append(hc); hSpan.setSpan(ForegroundColorSpan(RED), pos, pos+1, 0)
                    val pos2 = tSpan.length
                    tSpan.append(tc); tSpan.setSpan(ForegroundColorSpan(RED), pos2, pos2+1, 0)
                }
                hc == null -> {
                    val pos2 = tSpan.length
                    tSpan.append(tc!!); tSpan.setSpan(ForegroundColorSpan(RED), pos2, pos2+1, 0)
                }
                else -> {
                    val pos = hSpan.length
                    hSpan.append(hc!!); hSpan.setSpan(ForegroundColorSpan(RED), pos, pos+1, 0)
                }
            }
        }

        return Pair(hSpan, tSpan)
    }
}
