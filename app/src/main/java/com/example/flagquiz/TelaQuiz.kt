package com.example.flagquiz

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class TelaQuiz : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tela_quiz)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val bundle = intent.extras

        if (bundle != null) {
            println(bundle.getString("nome"))
            println("alunos mobile")
        }

        val flags = listOf(
            R.drawable.flag_franca,
            R.drawable.flag_china,
            R.drawable.flag_india,
            R.drawable.flag_ecuador,
            R.drawable.flag_argentina,
            R.drawable.flag_espanha,
            R.drawable.flag_filipinas,
            R.drawable.flag_jamaica,
            R.drawable.flag_venezuela,
            R.drawable.flag_portugal
        )

        val imgFlag: ImageView = findViewById(R.id.imgFlag)
        val randomFlag = flags.random()
        imgFlag.setImageResource(randomFlag)

    }

}