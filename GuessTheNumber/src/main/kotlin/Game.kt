package core

import kotlin.random.Random

class Game(private val playerName: String, private val difficulty: Difficulty) {

    private val secretNumber: Int = Random.nextInt(difficulty.range.first, difficulty.range.last + 1)
    private var attempts = 0

    fun start() {
        println("ik heb een getal in mijn hoofd tussen ${difficulty.range.first} en ${difficulty.range.last}.")
        println("Difficulty: ${difficulty.name}")

        while (true) {
            val guess = askForInput("welk getal is het denk je") { it.toIntOrNull() != null }?.toIntOrNull() ?: continue
            attempts++

            when {
                guess < secretNumber -> println("raad hoger")
                guess > secretNumber -> println("raad lager")
                else -> {
                    println("goedzo, het nummer was: $secretNumber.")
                    println("je hebt het geraden binnen $attempts pogingen.")
                    break
                }
            }
        }
    }
}
