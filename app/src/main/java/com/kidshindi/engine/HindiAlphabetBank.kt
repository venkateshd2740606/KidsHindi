package com.kidshindi.engine

import com.kidshindi.domain.model.HindiAlphabetEntry

object HindiAlphabetBank {

    val all: List<HindiAlphabetEntry> = listOf(
        entry("अ", "a", "अनार", "Pomegranate", "🍎", listOf("आ", "इ", "उ")),
        entry("आ", "aa", "आम", "Mango", "🥭", listOf("अ", "ई", "ऊ")),
        entry("इ", "i", "इमली", "Tamarind", "🌿", listOf("ई", "ए", "अ")),
        entry("ई", "ii", "ईख", "Sugarcane", "🎋", listOf("इ", "ऐ", "ओ")),
        entry("उ", "u", "उल्लू", "Owl", "🦉", listOf("ऊ", "अ", "ए")),
        entry("ऊ", "uu", "ऊन", "Wool", "🧶", listOf("उ", "ओ", "आ")),
        entry("ए", "e", "एड़ी", "Heel", "👣", listOf("ऐ", "इ", "ओ")),
        entry("ऐ", "ai", "ऐनक", "Glasses", "👓", listOf("ए", "ओ", "ई")),
        entry("ओ", "o", "ओखली", "Mortar", "🥣", listOf("औ", "उ", "ए")),
        entry("औ", "au", "औरत", "Woman", "👩", listOf("ओ", "आ", "ऐ")),
        entry("क", "ka", "कमल", "Lotus", "🪷", listOf("ख", "ग", "च")),
        entry("ख", "kha", "खरगोश", "Rabbit", "🐰", listOf("क", "ग", "घ")),
        entry("ग", "ga", "गाय", "Cow", "🐄", listOf("क", "ख", "घ")),
    )

    fun byIndex(index: Int): HindiAlphabetEntry = all[index.coerceIn(0, all.lastIndex)]

    fun byLetter(letter: String): HindiAlphabetEntry? =
        all.firstOrNull { it.letter == letter }

    private fun entry(
        letter: String,
        romanization: String,
        exampleWord: String,
        meaning: String,
        emoji: String,
        distractors: List<String>
    ): HindiAlphabetEntry = HindiAlphabetEntry(
        letter = letter,
        romanization = romanization,
        exampleWord = exampleWord,
        meaning = meaning,
        emoji = emoji,
        quizDistractors = distractors
    )
}
