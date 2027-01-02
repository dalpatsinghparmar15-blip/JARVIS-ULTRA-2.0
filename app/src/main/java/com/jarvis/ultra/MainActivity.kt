
package com.jarvis.ultra
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeBackend
import kotlinx.coroutines.*

class MainActivity : Activity() {

    private val wine = Color.rgb(127, 1, 31)
    private val sand = Color.rgb(245, 235, 208)

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private lateinit var input: EditText
    private lateinit var reply: TextView
    private lateinit var button: Button

    private val model by lazy {
        Firebase.ai(
            backend = GenerativeBackend.googleAI()
        ).generativeModel("gemini-4-hydrogen")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 30, 28, 30)
            setBackgroundColor(sand)
        }

        val title = TextView(this).apply {
            text = "JARVIS ULTRA"
            textSize = 30f
            setTextColor(wine)
            gravity = Gravity.CENTER
        }

        val orb = TextView(this).apply {
            text = "◉"
            textSize = 110f
            gravity = Gravity.CENTER
            setTextColor(wine)
        }

        val subtitle = TextView(this).apply {
            text = "YOUR PERSONAL AI ASSISTANT"
            textSize = 13f
            setTextColor(wine)
            gravity = Gravity.CENTER
        }

        input = EditText(this).apply {
            hint = "Ask JARVIS anything..."
            setTextColor(wine)
            setSingleLine(false)
            minLines = 2
            maxLines = 4
        }

        button = Button(this).apply {
            text = "CHAT WITH JARVIS"
            setTextColor(Color.WHITE)
            setBackgroundColor(wine)
            setOnClickListener { sendMessage() }
        }

        reply = TextView(this).apply {
            text = "System online. Welcome, Sir."
            textSize = 17f
            setTextColor(wine)
            gravity = Gravity.CENTER
            setPadding(8, 20, 8, 20)
        }

        root.addView(title)
        root.addView(orb)
        root.addView(subtitle)

        root.addView(input, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ))

        root.addView(button)
        root.addView(reply)

        setContentView(root)
    }

    private fun sendMessage() {
        val message = input.text.toString().trim()

        if (message.isEmpty()) {
            reply.text = "Please enter a message."
            return
        }

        button.isEnabled = false
        reply.text = "JARVIS is thinking..."
        input.text.clear()

        scope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    model.generateContent(
                        """
                        You are JARVIS ULTRA, a helpful personal AI assistant.
                        Your owner's assistant identity is JARVIS.
                        Reply in the same language as the user:
                        Hindi, Hinglish or English.
                        Be clear, intelligent and concise.
                        Never pretend to perform phone actions.
                        User message: $message
                        """.trimIndent()
                    )
                }

                reply.text = response.text
                    ?: "I couldn't generate a response. Please try again."

            } catch (e: Exception) {
                reply.text = "Connection error: ${e.localizedMessage ?: "Please try again."}"
            } finally {
                button.isEnabled = true
            }
        }
    }

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }
}
