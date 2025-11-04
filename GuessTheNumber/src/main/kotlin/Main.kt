package core

fun main() {
    println("welkom bij: raad het getal spel")

    val playerName = askForInput("voer je naam in") { it.isNotBlank() }
    println("hoi, $playerName begin met spelen ")

    do {
        val difficulty = chooseDifficulty()
        val game = Game(playerName, difficulty)
        game.start()

        val again = askForInput("opnieuw spelen? (y/n)") { it.lowercase() in listOf("y", "n") }
        if (again.lowercase() == "n") {
            println("goed gespeeld, $playerName! ")
            break
        }
    } while (true)
}
