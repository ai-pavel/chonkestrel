package xyz.znix.xftl.game

import xyz.znix.xftl.SILFontLoader

/**
 * Fitting items' short names into the boxes they're shown in, such as a
 * combined weapon's (see xyz.znix.xftl.weapons.WeaponSizes), whose "(x2)" or
 * "(x3)" can make it too long.
 */
object ShortNames {
    /**
     * [name], fitted into [maxLines] lines of [maxWidth] pixels in [font]:
     * as it is if it fits, or else with its long words cut down to their
     * first three letters and a full stop ("Halberd" to "Hal."), from left
     * to right, until it does. The "(x2)" stays as it is.
     */
    fun fit(name: String, font: SILFontLoader, maxWidth: Int, maxLines: Int): String {
        fun fits(text: String) = font.wrapString(text, maxWidth).size <= maxLines

        // (a mixed drone's tokens are short, so each line's width is
        // checked too, rather than letting one run over)
        if (MIXED_SEPARATOR in name) {
            return fitMixed(name) { text ->
                font.wrapString(text, maxWidth).let { lines ->
                    lines.size <= maxLines && lines.all { font.getWidth(it) <= maxWidth }
                }
            }
        }

        if (fits(name))
            return name

        val words = name.split(" ").toMutableList()
        for (i in words.indices) {
            val word = words[i]
            if (word.length <= ABBREVIATED_LENGTH + 1 || word.startsWith("("))
                continue
            words[i] = word.take(ABBREVIATED_LENGTH) + "."
            val shorter = words.joinToString(" ")
            if (fits(shorter))
                return shorter
        }
        return words.joinToString(" ")
    }

    /**
     * A mixed drone's name (see xyz.znix.xftl.weapons.MixedDrones), its
     * drones' tokens joined by " + " ("2×Cb1 + Bm2 + Fire"), with its longest
     * token cut down a step at a time until it [fits]: to three letters and
     * its number ("Огонь" to "Огн"), then to its first letter and number
     * ("Луч1" to "Л1", "Fire" to "F"). A token's count ("2×") stays.
     */
    private fun fitMixed(name: String, fits: (String) -> Boolean): String {
        val tokens = name.split(MIXED_SEPARATOR).map { token ->
            val count = token.takeWhile { it != '×' }.takeIf { it.length < token.length }?.let { "$it×" } ?: ""
            count to token.removePrefix(count)
        }
        val forms = tokens.map { (_, word) -> shorterForms(word) }
        val level = IntArray(tokens.size)

        fun text() = tokens.indices.joinToString(MIXED_SEPARATOR) { tokens[it].first + forms[it][level[it]] }

        while (!fits(text())) {
            val longest = tokens.indices.filter { level[it] + 1 < forms[it].size }
                .maxByOrNull { forms[it][level[it]].length } ?: break
            level[longest]++
        }
        return text()
    }

    // A token and its shorter forms: three letters (and its number), then a
    // letter (and its number)
    private fun shorterForms(token: String): List<String> {
        val number = token.takeLastWhile { it.isDigit() }
        val letters = token.dropLast(number.length)
        return listOf(token, letters.take(ABBREVIATED_LENGTH) + number, letters.take(1) + number).distinct()
    }

    // How many letters a long word is cut down to
    private const val ABBREVIATED_LENGTH = 3

    // What a mixed drone's tokens are joined by (see DroneBlueprint.MIXED_SEPARATOR)
    private const val MIXED_SEPARATOR = " + "
}
