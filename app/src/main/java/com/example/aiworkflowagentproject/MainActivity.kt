package com.example.aiworkflowagentproject

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etCommand: EditText
    private lateinit var btnExecute: Button
    private lateinit var txtResponse: TextView
    private lateinit var txtStatus: TextView

    private val brain = AgentBrain()
    private val executor = ActionExecutor()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize Views
        etCommand = findViewById(R.id.etCommand)
        btnExecute = findViewById(R.id.btnExecute)
        txtResponse = findViewById(R.id.txtResponse)
        txtStatus = findViewById(R.id.txtStatus)

        btnExecute.setOnClickListener {

            val command = etCommand.text.toString().trim()

            if (command.isEmpty()) {
                txtResponse.text = "⚠ Please enter a command."
                return@setOnClickListener
            }

            // Perception
            txtStatus.text = "👁️ Perceiving..."

            // Reasoning
            val intent = brain.process(command)

            txtStatus.text = "🧠 Reasoning..."

            // Action
            val response = executor.execute(intent, this)

            txtStatus.text = "🟢 Ready"

            txtResponse.text = response
        }
    }
}