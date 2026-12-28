
package com.kabakuuvvet1

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.text.InputType
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(12, 18, 15)
    private val green = Color.rgb(65, 220, 125)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 35, 24, 24)
            setBackgroundColor(bg)
        }

        val title = TextView(this).apply {
            text = "KABA KUVVET 1"
            textSize = 27f
            setTextColor(green)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "SİBER GÜVENLİK LABORATUVARI"
            textSize = 12f
            setTextColor(white)
            gravity = Gravity.CENTER
        }

        val password = EditText(this).apply {
            hint = "Analiz edilecek parolayı yaz"
            inputType = InputType.TYPE_CLASS_TEXT or
                InputType.TYPE_TEXT_VARIATION_PASSWORD
            setTextColor(white)
            setHintTextColor(Color.GRAY)
        }

        val passwordResult = TextView(this).apply {
            text = "Parola analizi bekleniyor..."
            textSize = 16f
            setTextColor(white)
        }

        val analyze = Button(this).apply {
            text = "PAROLA ANALİZ ET"
            setOnClickListener {
                val value = password.text.toString()
                passwordResult.text = analyzePassword(value)
            }
        }

        val hashInput = EditText(this).apply {
            hint = "Hash değerini gir"
            inputType = InputType.TYPE_CLASS_TEXT
            setTextColor(white)
            setHintTextColor(Color.GRAY)
        }

        val hashResult = TextView(this).apply {
            text = "Hash türü bekleniyor..."
            textSize = 16f
            setTextColor(white)
        }

        val hashButton = Button(this).apply {
            text = "HASH TÜRÜNÜ BUL"
            setOnClickListener {
                hashResult.text =
                    identifyHash(hashInput.text.toString())
            }
        }

        val info = TextView(this).apply {
            text = """
                ━━━━━━━━━━━━━━━━━
                MODÜLLER
                ━━━━━━━━━━━━━━━━━
                ✓ Parola analizcisi
                ✓ Hash tanımlama
                ✓ Yerel güvenlik laboratuvarı
                ✓ Çevrimdışı çalışma

                KABA KUVVET 1 - V1.0
            """.trimIndent()
            textSize = 14f
            setTextColor(green)
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(space(25))
        root.addView(label("PAROLA GÜVENLİĞİ"))
        root.addView(password)
        root.addView(analyze)
        root.addView(passwordResult)
        root.addView(space(25))
        root.addView(label("HASH ANALİZİ"))
        root.addView(hashInput)
        root.addView(hashButton)
        root.addView(hashResult)
        root.addView(space(30))
        root.addView(info)

        setContentView(ScrollView(this).apply {
            addView(root)
        })
    }

    private fun space(height: Int): TextView {
        return TextView(this).apply {
            this.height = height
        }
    }

    private fun label(value: String): TextView {
        return TextView(this).apply {
            text = value
            textSize = 17f
            setTextColor(green)
        }
    }

    private fun analyzePassword(value: String): String {
        if (value.isEmpty()) {
            return "Lütfen parola gir."
        }

        var score = 0

        if (value.length >= 8) score++
        if (value.length >= 12) score++
        if (value.any { it.isUpperCase() }) score++
        if (value.any { it.isLowerCase() }) score++
        if (value.any { it.isDigit() }) score++
        if (value.any { !it.isLetterOrDigit() }) score++

        val level = when {
            score <= 2 -> "ZAYIF"
            score <= 4 -> "ORTA"
            else -> "GÜÇLÜ"
        }

        return "Parola seviyesi: $level\n" +
            "Güvenlik puanı: $score / 6\n" +
            "Parola cihazdan gönderilmez."
    }

    private fun identifyHash(value: String): String {
        val hash = value.trim()

        if (!hash.matches(Regex("[a-fA-F0-9]+"))) {
            return "Geçersiz hex biçimi."
        }

        return when (hash.length) {
            32 -> "MD5 olası"
            40 -> "SHA-1 olası"
            64 -> "SHA-256 olası"
            128 -> "SHA-512 olası"
            else -> "Bilinen uzunluklarla eşleşmedi."
        } + "\nNot: Uzunluk tek başına hash türünü kanıtlamaz."
    }
}
