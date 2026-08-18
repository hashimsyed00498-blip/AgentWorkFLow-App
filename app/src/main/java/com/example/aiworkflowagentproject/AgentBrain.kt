package com.example.aiworkflowagentproject

class AgentBrain {

    private val detector = IntentDetector()

    fun process(command: String): String {
        return detector.detectIntent(command)
    }
}