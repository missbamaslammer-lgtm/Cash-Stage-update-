package com.example.audio

object RhymeAssistant {
    private val rhymeDictionary = mapOf(
        "stage" to listOf("gauge", "rage", "page", "cage", "wage", "blaze", "amaze", "engage"),
        "cash" to listOf("flash", "smash", "dash", "crash", "stash", "blast", "fast", "clash"),
        "drop" to listOf("top", "pop", "lock", "block", "stop", "chop", "glock", "clock"),
        "beat" to listOf("heat", "street", "defeat", "repeat", "elite", "feet", "concrete", "complete"),
        "fire" to listOf("wire", "higher", "desire", "empire", "entire", "inspire", "sire"),
        "flow" to listOf("glow", "pro", "blow", "show", "know", "solo", "tempo", "shadow"),
        "mic" to listOf("strike", "spike", "hype", "tight", "flight", "sight", "knite", "ignite"),
        "slam" to listOf("bam", "damn", "gram", "champ", "stamp", "vamp", "cram"),
        "king" to listOf("ring", "bring", "wing", "sing", "string", "swing", "bling"),
        "queen" to listOf("clean", "mean", "screen", "scene", "dream", "beam", "routine"),
        "trap" to listOf("rap", "clap", "map", "snap", "strap", "cap", "track"),
        "bars" to listOf("stars", "scars", "mars", "cars", "shards", "guards", "charts"),
        "drill" to listOf("kill", "skill", "thrill", "chill", "spill", "bill", "real", "steel"),
        "game" to listOf("fame", "aim", "flame", "name", "claim", "shame", "tame"),
        "win" to listOf("spin", "twin", "grin", "chin", "begin", "within", "skin")
    )

    private val punchlines = listOf(
        "Step in the arena and they forfeit before the first drop!",
        "Every single syllable is verified gold in the vault.",
        "Cash Stage royalty, counting CSB while they scramble for the tempo.",
        "Heavyweight 808s shaking the floorboards from Atlanta to London.",
        "Automatic cadence snapping on the grid with laser precision.",
        "They claiming they the king until Miss Bama takes the mic.",
        "Punchlines hitting heavier than a titanium sledgehammer."
    )

    fun findRhymes(word: String): List<String> {
        val clean = word.trim().lowercase().filter { it.isLetter() }
        if (clean.isEmpty()) return emptyList()

        // Exact match from dictionary
        rhymeDictionary[clean]?.let { return it }

        // Suffix phonetic match
        for ((key, rhymes) in rhymeDictionary) {
            if (clean.endsWith(key) || key.endsWith(clean)) {
                return rhymes
            }
        }

        // Common suffix fallback rhymes
        if (clean.endsWith("ing")) return listOf("swing", "bring", "king", "bling", "ring")
        if (clean.endsWith("er") || clean.endsWith("ar")) return listOf("harder", "starter", "smarter", "barter")
        if (clean.endsWith("in")) return listOf("win", "spin", "grin", "twin", "within")
        if (clean.endsWith("at")) return listOf("flat", "spat", "combat", "format", "stat")
        if (clean.endsWith("ay")) return listOf("play", "display", "slay", "relay", "array")
        if (clean.endsWith("ow")) return listOf("glow", "flow", "blow", "show", "pro")

        return listOf("blaze", "amaze", "phase", "crave", "brave", "wave")
    }

    fun countSyllables(text: String): Int {
        val words = text.lowercase().split(Regex("\\s+")).filter { it.isNotBlank() }
        var total = 0
        for (word in words) {
            val clean = word.filter { it.isLetter() }
            if (clean.length <= 3) {
                total += 1
                continue
            }
            var count = 0
            var prevIsVowel = false
            val vowels = setOf('a', 'e', 'i', 'o', 'u', 'y')
            for (char in clean) {
                val isVowel = char in vowels
                if (isVowel && !prevIsVowel) count++
                prevIsVowel = isVowel
            }
            if (clean.endsWith("e") && count > 1) count--
            total += count.coerceAtLeast(1)
        }
        return total
    }

    fun getRandomPunchline(): String {
        return punchlines.random()
    }
}
