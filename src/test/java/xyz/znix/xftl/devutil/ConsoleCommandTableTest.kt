package xyz.znix.xftl.devutil

import org.junit.Assert.assertEquals
import org.junit.Test
import xyz.znix.xftl.Blueprint
import xyz.znix.xftl.game.Achievement
import xyz.znix.xftl.game.ShipFamily
import xyz.znix.xftl.shipgen.EnemyShipSpec
import java.io.File
import java.lang.reflect.Method
import java.lang.reflect.Parameter

/**
 * The console's commands (the [ConsoleCommand]-annotated methods in
 * DebugCommands) are listed in a table in it, `generatedCommands`, as the
 * browser version can't find them by reflection (see ConsoleCommandProvider).
 * This writes that table, from the methods' annotations, and checks it's up
 * to date: after adding or changing a command, run
 *
 *     XFTL_UPDATE_CONSOLE_TABLE=1 ./gradlew test --tests '*ConsoleCommandTableTest*'
 *
 * to write it again.
 */
class ConsoleCommandTableTest {
    @Test
    fun theTableOfCommandsIsUpToDate() {
        val file = File("src/main/java/xyz/znix/xftl/devutil/DebugCommands.kt")
        val source = file.readText()
        val start = source.indexOf(START)
        val end = source.indexOf(END)
        check(start >= 0 && end > start) { "No table of commands in $file" }

        val table = START + "\n" + table(DebugCommands::class.java)
        val written = source.substring(start, end)
        if (written != table && System.getenv("XFTL_UPDATE_CONSOLE_TABLE") == "1") {
            file.writeText(source.substring(0, start) + table + source.substring(end))
            return
        }
        assertEquals(
            "The console's table of commands is out of date: run " +
                    "XFTL_UPDATE_CONSOLE_TABLE=1 ./gradlew test --tests '*ConsoleCommandTableTest*'",
            table, written
        )
    }

    /** The table of commands for [type]'s [ConsoleCommand] methods, as Kotlin, sorted by name. */
    private fun table(type: Class<*>): String {
        val methods = type.declaredMethods.filter { it.getAnnotation(ConsoleCommand::class.java) != null }
            .sortedBy { it.getAnnotation(ConsoleCommand::class.java).name }
        return buildString {
            append("    @Suppress(\"UNCHECKED_CAST\", \"RedundantSuppression\")\n")
            append("    override fun generatedCommands(): List<DebugConsole.Cmd> = listOf(\n")
            for (method in methods)
                append(command(method))
            append("    )\n")
        }
    }

    private fun command(method: Method): String {
        val name = method.getAnnotation(ConsoleCommand::class.java).name
        val help = method.getAnnotation(CmdHelp::class.java)?.help ?: "No help message provided."

        val params = ArrayList<String>()
        val casts = ArrayList<String>()
        var isVarArg = false
        for ((index, param) in method.parameters.withIndex()) {
            check(!isVarArg) { "Found parameter ${param.name} after the vararg parameter in $method" }
            if (param.isAnnotationPresent(CmdVarArg::class.java)) {
                isVarArg = true
                casts += "a[$index] as List<String>"
                continue
            }
            val (processor, expression) = processor(param, method)
            processor.validate(param)
            val paramName = param.getAnnotation(ParName::class.java)?.name ?: param.name ?: "param${params.size}"
            params += "DebugConsole.CmdParameter($expression, ${quote(paramName)})"
            casts += "a[$index] as ${kotlinType(param.type)}"
        }

        return buildString {
            append("        DebugConsole.Cmd(\n")
            append("            ").append(quote(name)).append(",\n")
            append("            listOf(").append(params.joinToString(", ")).append("),\n")
            append("            ").append(isVarArg).append(",\n")
            // (with no arguments, the lambda's is unused: _)
            append("            { ").append(if (casts.isEmpty()) "_" else "a").append(" -> ").append(method.name).append('(').append(casts.joinToString(", ")).append(") },\n")
            append("            ").append(quote(help)).append("\n")
            append("        ),\n")
        }
    }

    // The type processor for [param] (as the console had found it by
    // reflection), and the Kotlin that makes it
    private fun processor(param: Parameter, method: Method): Pair<ArgumentTypeProcessor, String> {
        val annotation = param.getAnnotation(ParType::class.java)
        if (annotation != null) {
            // (an object: its INSTANCE)
            val type = annotation.type.java
            val instance = type.getField("INSTANCE").get(null) as ArgumentTypeProcessor
            return instance to kotlinType(type)
        }
        val type = param.type
        if (Blueprint::class.java.isAssignableFrom(type)) {
            @Suppress("UNCHECKED_CAST")
            return BlueprintTypeProcessor(type as Class<out Blueprint>) to "BlueprintTypeProcessor(${kotlinType(type)}::class.java)"
        }
        if (type.isEnum) {
            val constants = type.enumConstants.map { it as Enum<*> }
            return EnumTypeProcessor(type, constants) to
                    "EnumTypeProcessor(${kotlinType(type)}::class.java, enumValues<${kotlinType(type)}>().toList())"
        }
        return when (type) {
            EnemyShipSpec::class.java -> EnemyShipSpecProcessor to "EnemyShipSpecProcessor"
            Achievement::class.java -> AchievementProcessor to "AchievementProcessor"
            ShipFamily::class.java -> ShipFamilyProcessor to "ShipFamilyProcessor"
            String::class.java -> StringTypeProcessor to "StringTypeProcessor"
            Integer.TYPE -> IntTypeProcessor to "IntTypeProcessor"
            else -> error("Invalid parameter type ${param.type} for console command $method")
        }
    }

    // A class's name as Kotlin has it
    private fun kotlinType(type: Class<*>): String = when (type) {
        Integer.TYPE -> "Int"
        java.lang.Boolean.TYPE -> "Boolean"
        java.lang.Float.TYPE -> "Float"
        String::class.java -> "String"
        else -> type.name.replace('$', '.')
    }

    private fun quote(text: String): String = "\"" + text
        .replace("\\", "\\\\").replace("\"", "\\\"").replace("$", "\\$").replace("\n", "\\n") + "\""

    companion object {
        private const val START = "    // ---- The table of commands, written by ConsoleCommandTableTest: don't edit it ----"
        private const val END = "    // ---- The end of the table ----"
    }
}
