package com.bignerdranch.android.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat

class VtorAkran : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vtor_akran)

        val layout = findViewById<ConstraintLayout>(R.id.МtorLayout)
        val colorRes = intent.getIntExtra("BACKGROUND_COLOR", android.R.color.white)
        layout.setBackgroundColor(ContextCompat.getColor(this, colorRes))
    }

    fun nasad(view: View) {
        AlertDialog.Builder(this)
            .setTitle("Переход")
            .setMessage("Переход на прошлую страницу?")
            .setPositiveButton("Да") { _, _ ->
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
            }
            .setNegativeButton("Нет", null)
            .show()
    }
}