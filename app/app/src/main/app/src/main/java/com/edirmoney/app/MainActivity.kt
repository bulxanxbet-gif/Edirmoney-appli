
package com.edirmoney.app

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private lateinit var ussdInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val blue = Color.rgb(12, 65, 125)
        val green = Color.rgb(20, 155, 95)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(24, 35, 24, 24)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "Edirmoney"
        title.textSize = 30f
        title.gravity = Gravity.CENTER
        title.setTextColor(blue)
        title.setPadding(0, 15, 0, 25)
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Adeegyada SIM-kaaga hal meel"
        subtitle.textSize = 16f
        subtitle.gravity = Gravity.CENTER
        subtitle.setTextColor(Color.DKGRAY)
        layout.addView(subtitle)

        ussdInput = EditText(this)
        ussdInput.hint = "Geli lambarka USSD, tusaale *123#"
        ussdInput.textSize = 18f
        ussdInput.setSingleLine(true)
        ussdInput.inputType = 2
        layout.addView(ussdInput)

        val keypad = GridLayout(this)
        keypad.columnCount = 3
        keypad.rowCount = 4

        val keys = listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", "*", "0", "#")

        for (key in keys) {
            val button = Button(this)
            button.text = key
            button.textSize = 20f
            button.setOnClickListener {
                ussdInput.append(key)
            }
            keypad.addView(button)
        }

        layout.addView(keypad)

        val clear = Button(this)
        clear.text = "CLEAR"
        clear.setTextColor(Color.WHITE)
        clear.setBackgroundColor(blue)
        clear.setOnClickListener {
            ussdInput.text.clear()
        }
        layout.addView(clear)

        val dial = Button(this)
        dial.text = "DIAL NOW"
        dial.textSize = 18f
        dial.setTextColor(Color.WHITE)
        dial.setBackgroundColor(green)

        dial.setOnClickListener {
            val code = ussdInput.text.toString().trim()
            if (code.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_CALL)
                intent.data = Uri.parse("tel:" + Uri.encode(code))
                startActivity(intent)
            } else {
                Toast.makeText(this, "Fadlan geli lambarka USSD", Toast.LENGTH_SHORT).show()
            }
        }

        layout.addView(dial)

        setContentView(layout)
    }
}
