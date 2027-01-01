package com.jarvis.ultra

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val wine = Color.rgb(127, 1, 31)
    private val sand = Color.rgb(245, 235, 208)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.gravity = Gravity.CENTER
        root.setPadding(28, 30, 28, 30)
        root.setBackgroundColor(sand)

        val title = TextView(this)
        title.text = "JARVIS ULTRA"
        title.textSize = 30f
        title.setTextColor(wine)
        title.gravity = Gravity.CENTER

        val orb = TextView(this)
        orb.text = "◉"
        orb.textSize = 110f
        orb.gravity = Gravity.CENTER
        orb.setTextColor(wine)

        val subtitle = TextView(this)
        subtitle.text = "YOUR PERSONAL AI ASSISTANT"
        subtitle.textSize = 13f
        subtitle.setTextColor(wine)
        subtitle.gravity = Gravity.CENTER

        val input = EditText(this)
        input.hint = "Ask JARVIS anything..."
        input.setSingleLine(false)

        val button = Button(this)
        button.text = "CHAT WITH JARVIS"

        val reply = TextView(this)
        reply.text = "System online. Welcome, Sir."
        reply.textSize = 17f
        reply.setTextColor(wine)
        reply.gravity = Gravity.CENTER

        button.setOnClickListener {
            val message = input.text.toString().trim()
            reply.text = if (message.isEmpty()) {
                "Please enter a message."
            } else {
                "Message received: $message"
            }
        }

        root.addView(title)
        root.addView(orb)
        root.addView(subtitle)
        root.addView(input)
        root.addView(button)
        root.addView(reply)

        setContentView(root)
    }
}
