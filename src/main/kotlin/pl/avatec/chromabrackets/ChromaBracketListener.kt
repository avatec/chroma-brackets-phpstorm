package pl.avatec.chromabrackets

import com.intellij.openapi.editor.Editor
import com.intellij.openapi.editor.event.DocumentEvent
import com.intellij.openapi.editor.event.DocumentListener
import com.intellij.openapi.editor.event.EditorFactoryEvent
import com.intellij.openapi.editor.event.EditorFactoryListener
import com.intellij.openapi.editor.markup.HighlighterLayer
import com.intellij.openapi.editor.markup.HighlighterTargetArea
import com.intellij.openapi.editor.markup.RangeHighlighter
import com.intellij.openapi.editor.markup.TextAttributes
import com.intellij.ui.JBColor
import java.awt.Color
import java.awt.Font

class ChromaBracketListener : EditorFactoryListener {

    // Paleta kolorów dostosowana do jasnego i ciemnego motywu IDE
    private val colors = listOf(
        JBColor(Color(0xD97706), Color(0xFFD700)), // Złoty / Bursztynowy
        JBColor(Color(0x9333EA), Color(0xDA70D6)), // Fiolet / Orchidea
        JBColor(Color(0x0284C7), Color(0x179FFF)), // Błękitny
        JBColor(Color(0x16A34A), Color(0x4ADE80)), // Zielony
        JBColor(Color(0xE11D48), Color(0xFB7185))  // Koralowy / Różowy
    )

    private val editorHighlighters = mutableMapOf<Editor, MutableList<RangeHighlighter>>()

    override fun editorCreated(event: EditorFactoryEvent) {
        val editor = event.editor
        val project = editor.project ?: return

        updateHighlights(editor)

        editor.document.addDocumentListener(object : DocumentListener {
            override fun documentChanged(e: DocumentEvent) {
                updateHighlights(editor)
            }
        }, project)
    }

    override fun editorReleased(event: EditorFactoryEvent) {
        editorHighlighters.remove(event.editor)
    }

    private fun updateHighlights(editor: Editor) {
        val markupModel = editor.markupModel
        val existing = editorHighlighters.getOrPut(editor) { mutableListOf() }

        existing.forEach { markupModel.removeHighlighter(it) }
        existing.clear()

        val text = editor.document.charsSequence
        val stack = ArrayDeque<Pair<Char, Int>>()
        var inSingleQuote = false
        var inDoubleQuote = false
        var escapeNext = false

        for (i in text.indices) {
            val c = text[i]

            if (escapeNext) {
                escapeNext = false
                continue
            }
            if (c == '\\') {
                escapeNext = true
                continue
            }

            if (c == '\'' && !inDoubleQuote) {
                inSingleQuote = !inSingleQuote
                continue
            }
            if (c == '"' && !inSingleQuote) {
                inDoubleQuote = !inDoubleQuote
                continue
            }
            if (inSingleQuote || inDoubleQuote) continue

            when (c) {
                '(', '[', '{' -> {
                    val depth = stack.size
                    stack.addLast(c to depth)
                    applyColor(editor, i, depth, existing)
                }
                ')', ']', '}' -> {
                    if (stack.isNotEmpty()) {
                        val (openChar, depth) = stack.last()
                        if (isMatchingPair(openChar, c)) {
                            stack.removeLast()
                            applyColor(editor, i, depth, existing)
                        }
                    }
                }
            }
        }
    }

    private fun isMatchingPair(open: Char, close: Char): Boolean {
        return (open == '(' && close == ')') ||
               (open == '[' && close == ']') ||
               (open == '{' && close == '}')
    }

    private fun applyColor(
        editor: Editor,
        offset: Int,
        depth: Int,
        list: MutableList<RangeHighlighter>
    ) {
        val color = colors[depth % colors.size]
        val attributes = TextAttributes(color, null, null, null, Font.PLAIN)
        val highlighter = editor.markupModel.addRangeHighlighter(
            offset,
            offset + 1,
            HighlighterLayer.ADDITIONAL_SYNTAX,
            attributes,
            HighlighterTargetArea.EXACT_RANGE
        )
        list.add(highlighter)
    }
}