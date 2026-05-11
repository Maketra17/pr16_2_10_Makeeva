package com.bignerdranch.android.myapplication

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val layout = findViewById<ConstraintLayout>(R.id.mainLayout)
        val edit = findViewById<EditText>(R.id.editText)
        val btn = findViewById<Button>(R.id.button)

        val sharedPref = getSharedPreferences("AppConfig", Context.MODE_PRIVATE)
        var launchCount = sharedPref.getInt("launch_count", 0)
        launchCount++
        sharedPref.edit().putInt("launch_count", launchCount).apply()

        if (launchCount == 1) {
            btn.setOnClickListener {
                val input = edit.text.toString().lowercase().trim()

                if (input == "красный" || input == "зеленый" || input == "зелёный") {
                    edit.error = "Этот цвет запрещен при первом запуске!"
                }

                val colorId = when (input) {
                    "лимонный" -> R.color.limon
                    "голубой" -> R.color.blu
                    "серый" -> R.color.cer
                    else -> null
                }

                if (colorId != null) {
                    layout.setBackgroundColor(ContextCompat.getColor(this, colorId))
                    handle(colorId)
                } else {
                    edit.error = "Введите: лимонный, голубой или серый"
                }
            }
        } else {
            val colorRes = if (launchCount % 2 == 0) R.color.green else R.color.red
            layout.setBackgroundColor(ContextCompat.getColor(this, colorRes))

            btn.setOnClickListener {
                handle(colorRes)
            }
        }
    }

    private fun handle(colorToPass: Int) {
        AlertDialog.Builder(this)
            .setTitle("Переход")
            .setMessage("Переход на следующую страницу?")
            .setPositiveButton("Да") { _, _ ->
                val intent = Intent(this, VtorAkran::class.java)
                intent.putExtra("BACKGROUND_COLOR", colorToPass)
                startActivity(intent)
            }
            .setNegativeButton("Нет", null)
            .show()
    }
}