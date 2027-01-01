package com.smartkeyboard.ai

import android.inputmethodservice.InputMethodService
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class SmartKeyboardService : InputMethodService() {
    private var upper = false
    private var symbols = false

    override fun onCreateInputView(): View {
        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(5), dp(7), dp(5), dp(7))
            minimumHeight = dp(300)
            setBackgroundColor(Color.rgb(22, 25, 31))
        }
        val toolbar = LinearLayout(this).apply {
            gravity = Gravity.CENTER
            minimumHeight = dp(42)
        }
        listOf("AI Tools", "GIFs", "Clipboard", "🎙").forEach { label ->
            toolbar.addView(key(label, 12f) {
                val message = when (label) {
                    "AI Tools" -> "AI writing tools are planned for the next build."
                    "GIFs" -> "GIF search and generation are planned."
                    "Clipboard" -> "Clipboard vault is planned."
                    else -> "Voice typing is planned."
                }
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            }, weighted())
        }
        panel.addView(toolbar)
        val rows = if (!symbols) listOf("qwertyuiop", "asdfghjkl", "⇧zxcvbnm⌫")
            else listOf("1234567890", "@#$%&-*+()", "!?.,:;'⌫")
        rows.forEach { row ->
            val line = LinearLayout(this).apply {
                gravity = Gravity.CENTER
                minimumHeight = dp(54)
            }
            row.forEach { ch ->
                val label = when (ch) {
                    '⇧' -> "⇧"
                    '⌫' -> "⌫"
                    else -> if (upper && ch.isLetter()) ch.uppercase() else ch.toString()
                }
                line.addView(key(label, 18f) {
                    when (label) {
                        "⇧" -> { upper = !upper; setInputView(onCreateInputView()) }
                        "⌫" -> currentInputConnection?.deleteSurroundingText(1, 0)
                        else -> currentInputConnection?.commitText(label, 1)
                    }
                }, weighted())
            }
            panel.addView(line)
        }
        val bottom = LinearLayout(this).apply {
            gravity = Gravity.CENTER
            minimumHeight = dp(56)
        }
        bottom.addView(key("?123", 14f) { symbols = !symbols; setInputView(onCreateInputView()) }, weighted(1.4f))
        bottom.addView(key("😊", 18f) { currentInputConnection?.commitText("😊", 1) }, weighted())
        bottom.addView(key(",", 18f) { currentInputConnection?.commitText(",", 1) }, weighted())
        bottom.addView(key("English ·", 15f) { currentInputConnection?.commitText(" ", 1) }, weighted(4f))
        bottom.addView(key(".", 18f) { currentInputConnection?.commitText(".", 1) }, weighted())
        bottom.addView(key("↵", 18f) {
            val action = currentInputEditorInfo?.imeOptions?.and(EditorInfo.IME_MASK_ACTION)
            if (action != null && action != EditorInfo.IME_ACTION_NONE) currentInputConnection?.performEditorAction(action)
            else currentInputConnection?.commitText("\n", 1)
        }, weighted(1.3f))
        panel.addView(bottom)
        return panel
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private fun weighted(weight: Float = 1f) = LinearLayout.LayoutParams(0, dp(52), weight).apply {
        setMargins(dp(2), dp(3), dp(2), dp(3))
    }

    private fun key(label: String, size: Float, action: () -> Unit) = TextView(this).apply {
        text = label
        textSize = size
        gravity = Gravity.CENTER
        setTextColor(Color.WHITE)
        typeface = Typeface.DEFAULT_BOLD
        setBackgroundColor(Color.rgb(53, 59, 70))
        isClickable = true
        setOnClickListener { action() }
    }
}
