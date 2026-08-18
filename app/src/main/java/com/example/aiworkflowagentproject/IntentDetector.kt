package com.example.aiworkflowagentproject

class IntentDetector {

    fun detectIntent(command: String): String {

        val text = command.lowercase()

        return when {

            text.contains("hello") || text.contains("hi") ->
                "GREETING"

            text.contains("time") ->
                "SHOW_TIME"

            text.contains("date") ->
                "SHOW_DATE"

            text.contains("google") ->
                "OPEN_GOOGLE"

            text.contains("youtube") ->
                "OPEN_YOUTUBE"

            text.contains("help") ->
                "HELP"

            else ->
                "UNKNOWN"
        }
    }
}