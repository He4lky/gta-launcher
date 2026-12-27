package com.ferhatozcelik.jetpackcomposetemplate.ui.activitys

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.core.content.ContextCompat

class CrashReportActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val stackTrace = intent.getStringExtra(EXTRA_STACK_TRACE)
            ?: "Stack trace was not provided."

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(24), dp(20), dp(20))
            setBackgroundColor(ContextCompat.getColor(this@CrashReportActivity, android.R.color.black))
        }
        val title = TextView(this).apply {
            text = "ОШИБКА ЗАПУСКА"
            textSize = 20f
            setTextColor(0xFFA8E6B9.toInt())
            gravity = Gravity.START
        }
        val description = TextView(this).apply {
            text = "Скопируйте текст ошибки и отправьте его разработчику."
            textSize = 14f
            setTextColor(0xFFE0E8E7.toInt())
            setPadding(0, dp(8), 0, dp(16))
        }
        val trace = TextView(this).apply {
            text = stackTrace
            textSize = 12f
            typeface = android.graphics.Typeface.MONOSPACE
            setTextColor(0xFFD8E0DF.toInt())
            setTextIsSelectable(true)
            ellipsize = null
            maxLines = Int.MAX_VALUE
            setPadding(dp(12), dp(12), dp(12), dp(12))
            setBackgroundColor(0xFF15201F.toInt())
        }
        val scrollView = ScrollView(this).apply {
            isFillViewport = true
            addView(
                trace,
                ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
            )
        }

        root.addView(title)
        root.addView(description)
        root.addView(
            scrollView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )
        setContentView(root)
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    companion object {
        const val EXTRA_STACK_TRACE = "com.ferhatozcelik.jetpackcomposetemplate.STACK_TRACE"
    }
}
