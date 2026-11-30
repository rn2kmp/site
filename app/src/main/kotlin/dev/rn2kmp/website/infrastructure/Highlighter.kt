package dev.rn2kmp.website.infrastructure

/**
 * A small server side syntax highlighter: enough for the Kotlin, TypeScript and shell snippets of the
 * documentation, with no script to ship and no external request.
 */
object Highlighter {

    private val kotlinKeywords = setOf(
        "package", "import", "class", "interface", "object", "fun", "val", "var", "return", "if", "else", "when",
        "for", "while", "in", "is", "as", "null", "true", "false", "override", "private", "public", "internal",
        "data", "enum", "suspend", "by", "typealias", "this", "super", "companion", "expect", "actual", "it",
    )
    private val scriptKeywords = setOf(
        "import", "from", "export", "default", "const", "let", "var", "function", "return", "if", "else", "new",
        "type", "interface", "async", "await", "null", "undefined", "true", "false", "typeof", "as", "class",
    )
    private val shellKeywords = setOf("cd", "npm", "npx", "export", "git", "rm", "mkdir", "cp", "ls", "cat", "echo")

    private class Grammar(val keywords: Set<String>, val lineComment: String, val types: Boolean) {
        val regex = Regex(
            buildString {
                append("(?<c>")
                append(if (lineComment == "#") "(?<![^\\s])#[^\\n]*" else "//[^\\n]*|/\\*[\\s\\S]*?\\*/")
                append(")|(?<s>\"(?:\\\\.|[^\"\\\\\\n])*\"|'(?:\\\\.|[^'\\\\\\n])*'|`(?:\\\\.|[^`\\\\])*`)")
                append("|(?<a>@[A-Za-z_]\\w*)")
                append("|(?<f>(?<![\\w-])--?[A-Za-z][\\w-]*)")
                append("|(?<n>\\b\\d[\\d_.]*\\b)")
                append("|(?<w>[A-Za-z_$][\\w$]*)")
            }
        )
    }

    private val grammars = mapOf(
        "kotlin" to Grammar(kotlinKeywords, "//", types = true),
        "kts" to Grammar(kotlinKeywords, "//", types = true),
        "typescript" to Grammar(scriptKeywords, "//", types = true),
        "ts" to Grammar(scriptKeywords, "//", types = true),
        "tsx" to Grammar(scriptKeywords, "//", types = true),
        "javascript" to Grammar(scriptKeywords, "//", types = true),
        "json" to Grammar(setOf("true", "false", "null"), "//", types = false),
        "bash" to Grammar(shellKeywords, "#", types = false),
        "sh" to Grammar(shellKeywords, "#", types = false),
    )

    fun escape(text: String) = text
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace("\"", "&quot;")

    fun highlight(code: String, language: String?): String {
        val grammar = language?.lowercase()?.let(grammars::get) ?: return escape(code)
        val out = StringBuilder()
        var last = 0
        for (match in grammar.regex.findAll(code)) {
            out.append(escape(code.substring(last, match.range.first)))
            val text = match.value
            val groups = match.groups as MatchNamedGroupCollection
            val css = when {
                groups["c"] != null -> "c"
                groups["s"] != null -> "s"
                groups["a"] != null -> "a"
                groups["f"] != null -> "f"
                groups["n"] != null -> "n"
                text in grammar.keywords -> "k"
                grammar.types && text[0].isUpperCase() -> "t"
                else -> null
            }
            out.append(if (css == null) escape(text) else "<span class=\"tk-$css\">${escape(text)}</span>")
            last = match.range.last + 1
        }
        out.append(escape(code.substring(last)))
        return out.toString()
    }
}
