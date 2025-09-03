package com.example.flagquiz

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun goNextActivity(view: View) {

        val input1 = findViewById<EditText>(R.id.nomeJogador)

        val nome: String = input1.text.toString()

        val intent = Intent(this, TelaQuiz::class.java)


        intent.putExtra("nome", nome)

        startActivity(intent)

//        fun iniciarJogo(view: View) {
//            val campoNomeJogador = findViewById<EditText>(R.id.campoNomeJogador)
//            val nomeJogador = campoNomeJogador.text.toString()
//
//            val intencao = Intent(this, AtividadeQuiz::class.java)
//            intencao.putExtra("NOME_JOGADOR", nomeJogador)
//            startActivity(intencao)
//        }
//    }
    }
}