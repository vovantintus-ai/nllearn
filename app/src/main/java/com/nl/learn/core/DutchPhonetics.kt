package com.nl.learn.core

/**
 * Phonetic transcription for Dutch words.
 * Provides approximate pronunciation guide for Russian/English speakers.
 */
object DutchPhonetics {

    /**
     * Returns phonetic transcription in Russian approximation.
     * E.g. "hallo" → "хал-ЛО"
     */
    fun transcribeRu(word: String): String {
        var w = word.lowercase().trim()

        // Multi-char replacements (order matters — longer first)
        val rules = listOf(
            "sch" to "сх",
            "tch" to "ч",
            "igh" to "ай",
            "aai" to "аай",
            "ooi" to "ооий",
            "oei" to "уий",
            "eeu" to "еэу",
            "ieu" to "иёу",
            "ijk" to "эйк",
            "ijl" to "эйл",
            "ijn" to "эйн",
            "ijs" to "эйс",
            "ijp" to "эйп",
            "cht" to "хт",
            "ngs" to "нгс",
            "tje" to "чe",
            "ij"  to "эй",
            "ei"  to "эй",
            "ou"  to "ав",
            "au"  to "ав",
            "eu"  to "ёу",
            "oe"  to "у",
            "ui"  to "ёэ",
            "ie"  to "и",
            "aa"  to "а",
            "ee"  to "е",
            "oo"  to "о",
            "uu"  to "ю",
            "ng"  to "нг",
            "nk"  to "нк",
            "ch"  to "х",
            "ck"  to "к",
            "ph"  to "ф",
            "th"  to "т",
            "wij" to "вэй",
            "w"   to "в",
            "j"   to "й",
            "v"   to "в",
            "g"   to "х",
            "y"   to "и",
            "c"   to "к",
            "z"   to "з",
            "x"   to "кс",
            "q"   to "к",
            "a"   to "а",
            "e"   to "е",
            "i"   to "и",
            "o"   to "о",
            "u"   to "у",
            "b"   to "б",
            "d"   to "д",
            "f"   to "ф",
            "h"   to "х",
            "k"   to "к",
            "l"   to "л",
            "m"   to "м",
            "n"   to "н",
            "p"   to "п",
            "r"   to "р",
            "s"   to "с",
            "t"   to "т"
        )

        var result = w
        // Apply multi-char rules with placeholder to avoid double-replacement
        val multiChar = rules.filter { it.first.length > 1 }
        val singleChar = rules.filter { it.first.length == 1 }

        multiChar.forEach { (from, to) ->
            result = result.replace(from, to)
        }
        singleChar.forEach { (from, to) ->
            result = result.replace(from, to)
        }

        return result.replaceFirstChar { it.uppercase() }
    }

    /**
     * Returns phonetic transcription in English approximation (IPA-like).
     */
    fun transcribeEn(word: String): String {
        var w = word.lowercase().trim()

        val rules = listOf(
            "sch" to "skh",
            "ij"  to "ay",
            "ei"  to "ay",
            "ou"  to "ow",
            "au"  to "ow",
            "eu"  to "ur",
            "oe"  to "oo",
            "ui"  to "ow-ee",
            "ie"  to "ee",
            "aa"  to "ah",
            "ee"  to "ay",
            "oo"  to "oh",
            "uu"  to "ew",
            "ng"  to "ng",
            "ch"  to "kh",
            "ck"  to "k",
            "tje" to "ch",
            "w"   to "v",
            "j"   to "y",
            "v"   to "v",
            "g"   to "kh",
            "y"   to "ee"
        )

        var result = w
        rules.forEach { (from, to) ->
            result = result.replace(from, to)
        }
        return "[${result}]"
    }

    /**
     * Returns stress hint — syllable count approximation
     */
    fun syllableCount(word: String): Int {
        val vowels = "aeiouyAEIOUY"
        val dipthongs = listOf("ij", "ei", "ou", "au", "eu", "oe", "ui", "ie", "aa", "ee", "oo", "uu")
        var w = word.lowercase()
        dipthongs.forEach { d -> w = w.replace(d, "X") }
        return w.count { it in vowels || it == 'X' }.coerceAtLeast(1)
    }

    /**
     * Levenshtein distance for pronunciation scoring
     */
    fun similarity(spoken: String, target: String): Int {
        val s = spoken.lowercase().trim()
        val t = target.lowercase().trim()
        if (s == t) return 100

        val m = s.length
        val n = t.length
        if (m == 0) return 0
        if (n == 0) return 0

        val dp = Array(m + 1) { IntArray(n + 1) }
        for (i in 0..m) dp[i][0] = i
        for (j in 0..n) dp[0][j] = j

        for (i in 1..m) {
            for (j in 1..n) {
                dp[i][j] = if (s[i - 1] == t[j - 1]) dp[i - 1][j - 1]
                else 1 + minOf(dp[i - 1][j], dp[i][j - 1], dp[i - 1][j - 1])
            }
        }

        val maxLen = maxOf(m, n)
        val dist = dp[m][n]
        return ((maxLen - dist).toFloat() / maxLen * 100).toInt().coerceIn(0, 100)
    }
}
