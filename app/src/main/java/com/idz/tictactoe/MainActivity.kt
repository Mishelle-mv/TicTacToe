package com.idz.tictactoe

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvTurn: TextView
    private lateinit var tvResult: TextView
    private lateinit var btnPlayAgain: Button
    private lateinit var buttons: Array<Array<Button>>

    private var currentPlayer = "X"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Views
        tvTurn = findViewById(R.id.tvTurn)
        tvResult = findViewById(R.id.tvResult)
        btnPlayAgain = findViewById(R.id.btnPlayAgain)

        // 3x3 board
        buttons = arrayOf(
            arrayOf(
                findViewById(R.id.btn00),
                findViewById(R.id.btn01),
                findViewById(R.id.btn02)
            ),
            arrayOf(
                findViewById(R.id.btn10),
                findViewById(R.id.btn11),
                findViewById(R.id.btn12)
            ),
            arrayOf(
                findViewById(R.id.btn20),
                findViewById(R.id.btn21),
                findViewById(R.id.btn22)
            )
        )

        resetUi()

        // Click listeners
        for (r in 0..2) {
            for (c in 0..2) {
                buttons[r][c].setOnClickListener {
                    // אם התא כבר תפוס – לא עושים כלום
                    if (buttons[r][c].text.isNotEmpty()) return@setOnClickListener

                    // שמים X או O
                    buttons[r][c].text = currentPlayer

                    // לא מנטרלים Enable (שזה משנה עיצוב),
                    // רק מונעים לחיצה חוזרת על אותו תא
                    buttons[r][c].isClickable = false

                    // מחליפים תור
                    currentPlayer = if (currentPlayer == "X") "O" else "X"
                    tvTurn.text = "${currentPlayer}'s turn"
                }
            }
        }

        btnPlayAgain.setOnClickListener {
            resetUi()
        }
    }

    private fun resetUi() {
        currentPlayer = "X"
        tvTurn.text = "X's turn"
        tvResult.text = ""
        btnPlayAgain.visibility = View.GONE

        for (r in 0..2) {
            for (c in 0..2) {
                buttons[r][c].text = ""
                buttons[r][c].isEnabled = true
                buttons[r][c].isClickable = true
            }
        }
    }
}
