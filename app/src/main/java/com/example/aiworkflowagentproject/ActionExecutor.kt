package com.example.aiworkflowagentproject

import android.content.Context
import android.content.Intent
import android.net.Uri
import java.text.SimpleDateFormat
import java.util.*

class ActionExecutor {

    fun execute(intent: String, context: Context): String {

        return when (intent) {

            "GREETING" ->
                "👋 Hello! Welcome to AgentX."

            "GOODBYE" ->
                "👋 Goodbye!"

            "SHOW_TIME" ->
                "🕒 " + SimpleDateFormat(
                    "hh:mm a",
                    Locale.getDefault()
                ).format(Date())

            "SHOW_DATE" ->
                "📅 " + SimpleDateFormat(
                    "dd MMM yyyy",
                    Locale.getDefault()
                ).format(Date())

            "OPEN_GOOGLE" -> {

                val browser = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.google.com")
                )

                context.startActivity(browser)

                "🌐 Opening Google..."

            }

            "OPEN_YOUTUBE" -> {

                val youtube = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.youtube.com")
                )

                context.startActivity(youtube)

                "▶ Opening YouTube..."

            }

            "HELP" ->
                """
Available Commands

• hello
• time
• date
• google
• youtube
• help
                """.trimIndent()

            else ->
                "❌ Sorry! I didn't understand."

        }

    }

}