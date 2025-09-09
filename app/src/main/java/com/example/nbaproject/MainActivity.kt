package com.example.nbaproject

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private var pontuacaoTimeA: Int = 0
    private var pontuacaoTimeB: Int = 0

    private lateinit var pTimeA: TextView
    private lateinit var pTimeB: TextView

    private lateinit var bTresPontosTimeA: Button
    private lateinit var bDoisPontosTimeA: Button
    private lateinit var bTiroLivreTimeA: Button
    private lateinit var bTresPontosTimeB: Button
    private lateinit var bDoisPontosTimeB: Button
    private lateinit var bTiroLivreTimeB: Button
    private lateinit var bReiniciar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_main)

        pTimeA = findViewById(R.id.placarTimeA)
        pTimeB = findViewById(R.id.placarTimeB)

        bTresPontosTimeA = findViewById(R.id.tresPontosA)
        bDoisPontosTimeA = findViewById(R.id.doisPontosA)
        bTiroLivreTimeA = findViewById(R.id.tiroLivreA)
        bTresPontosTimeB = findViewById(R.id.tresPontosB)
        bDoisPontosTimeB = findViewById(R.id.doisPontosB)
        bTiroLivreTimeB = findViewById(R.id.tiroLivreB)
        bReiniciar = findViewById(R.id.reiniciarPartida)

        bTresPontosTimeA.setOnClickListener { adicionarPontos(3, "A") }
        bDoisPontosTimeA.setOnClickListener { adicionarPontos(2, "A") }
        bTiroLivreTimeA.setOnClickListener { adicionarPontos(1, "A") }

        bTresPontosTimeB.setOnClickListener { adicionarPontos(3, "B") }
        bDoisPontosTimeB.setOnClickListener { adicionarPontos(2, "B") }
        bTiroLivreTimeB.setOnClickListener { adicionarPontos(1, "B") }

        bReiniciar.setOnClickListener { reiniciarPartida() }
    }

    fun adicionarPontos(pontos: Int, time: String) {
        if (time == "A") {
            pontuacaoTimeA += pontos
        } else {
            pontuacaoTimeB += pontos
        }
        atualizarPlacar()
    }

    private fun atualizarPlacar() {
        pTimeA.text = pontuacaoTimeA.toString()
        pTimeB.text = pontuacaoTimeB.toString()

        when {
            pontuacaoTimeA > pontuacaoTimeB -> {
                pTimeA.setTextColor(Color.BLUE)   // vencedor em azul
                pTimeB.setTextColor(Color.RED)    // perdedor em vermelho
            }
            pontuacaoTimeB > pontuacaoTimeA -> {
                pTimeB.setTextColor(Color.BLUE)
                pTimeA.setTextColor(Color.RED)
            }
            else -> {
                pTimeA.setTextColor(Color.BLACK)  // empate ou 0x0, preto
                pTimeB.setTextColor(Color.BLACK)
            }
        }
    }

    fun reiniciarPartida() {
        pontuacaoTimeA = 0
        pontuacaoTimeB = 0
        atualizarPlacar()
    }
}
