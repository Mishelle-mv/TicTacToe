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
    private var isGameActive = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        tvTurn = findViewById(R.id.tvTurn)
        tvResult = findViewById(R.id.tvResult)
        btnPlayAgain = findViewById(R.id.btnPlayAgain)

        // Initialize 3x3 board buttons
        buttons = arrayOf(
            arrayOf(findViewById(R.id.btn00), findViewById(R.id.btn01), findViewById(R.id.btn02)),
            arrayOf(findViewById(R.id.btn10), findViewById(R.id.btn11), findViewById(R.id.btn12)),
            arrayOf(findViewById(R.id.btn20), findViewById(R.id.btn21), findViewById(R.id.btn22))
        )

        resetUi()

        // Set click listeners for the board
        for (r in 0..2) {
            for (c in 0..2) {
                buttons[r][c].setOnClickListener {
                    onCellClicked(r, c)
                }
            }
        }

        btnPlayAgain.setOnClickListener {
            resetUi()
        }
    }

    private fun onCellClicked(r: Int, c: Int) {
        // If game ended or cell is occupied, do nothing
        if (!isGameActive || buttons[r][c].text.isNotEmpty()) return

        // Mark the cell
        buttons[r][c].text = currentPlayer
        buttons[r][c].isClickable = false

        // Check for win or draw
        if (checkWin()) {
            endGame("Player $currentPlayer Wins!")
        } else if (isBoardFull()) {
            endGame("It's a Draw!")
        } else {
            // Switch player turn
            currentPlayer = if (currentPlayer == "X") "O" else "X"
            tvTurn.text = "$currentPlayer's turn"
        }
    }

    private fun checkWin(): Boolean {
        // Check rows and columns
        for (i in 0..2) {
            if (isLineMatching(buttons[i][0], buttons[i][1], buttons[i][2])) return true
            if (isLineMatching(buttons[0][i], buttons[1][i], buttons[2][i])) return true
        }

        // Check diagonals
        if (isLineMatching(buttons[0][0], buttons[1][1], buttons[2][2])) return true
        if (isLineMatching(buttons[0][2], buttons[1][1], buttons[2][0])) return true

        return false
    }

    private fun isLineMatching(b1: Button, b2: Button, b3: Button): Boolean {
        val text = b1.text
        return text.isNotEmpty() && text == b2.text && text == b3.text
    }

    private fun isBoardFull(): Boolean {
        for (row in buttons) {
            for (button in row) {
                if (button.text.isEmpty()) return false
            }
        }
        return true
    }

    private fun endGame(message: String) {
        isGameActive = false
        tvResult.text = message
        tvTurn.text = "Game Over"
        btnPlayAgain.visibility = View.VISIBLE
    }

    private fun resetUi() {
        currentPlayer = "X"
        isGameActive = true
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
