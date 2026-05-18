fun main() {
    val words = listOf(
        "Listen1", "Silen@t", "Enl!ist", "listening",
        "Ear3th", "Hea.rt", "Hate'r", "Ha2tred",
        "Cat", "Act", "Ta1c", "Track",
        "Ra2t", "Tar", "A!rt", "Tea5r",
        "Evi-l", "Vi*le", "L1ive", "Vi2llage"
    )

    val result = groupAnagrams(words)

    result.forEach { group ->
        println("Anagrams: $group")
    }
}

fun groupAnagrams(words: List<String>): List<List<String>> {
    val groups = mutableMapOf<String, MutableSet<String>>()

    for (word in words) {
        val cleaned = word.lowercase().filter { it.isLetter() }
        val key = cleaned.toCharArray().sorted().joinToString("")
        groups.getOrPut(key) { mutableSetOf() }.add(cleaned)
    }

    return groups.values
        .filter { it.size > 1 }
        .map { it.toList() }
}