class Dealer {

    val cards = arrayOf(
        "Ace", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten",
        "Jack", "Queen", "King"
    )

    val cardWorth = mapOf(
        "Two" to 2, "Three" to 3, "Four" to 4, "Five" to 5, "Six" to 6, "Seven" to 7,
        "Eight" to 8, "Nine" to 9, "Ten" to 10, "Jack" to 10, "Queen" to 10, "King" to 10
    )
    
    val hand = mutableListOf<String>()

    fun reset() = hand.clear()

    fun getCard(): String {
        val drawnCard = cards.random()
        hand.add(drawnCard)
        return drawnCard
    }

    // uses implicit 'it' in lambda
    fun playerTotal(): Int {
        var total = 0
        hand.forEach {
            if (it == "Ace") {
                total += if (total + 11 > 21) 1 else 11
            } else {
                total += cardWorth[it] ?: 0
            }
        }
        return total
    }

    fun bust() = playerTotal() > 21
}


class Player {
    var money = 96

    val cards = arrayOf(
        "Ace", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten",
        "Jack", "Queen", "King"
    )

    val cardWorth = mapOf(
        "Two" to 2, "Three" to 3, "Four" to 4, "Five" to 5, "Six" to 6, "Seven" to 7,
        "Eight" to 8, "Nine" to 9, "Ten" to 10, "Jack" to 10, "Queen" to 10, "King" to 10
    )

    val hand = mutableListOf<String>()

    fun reset() = hand.clear()

    fun getCard(): String {
        val drawnCard = cards.random()

        // Example: scope function + lambda with receiver
        hand.apply { add(drawnCard) }

        return drawnCard
    }

    fun playerTotal(): Int {
        var total = 0
        hand.forEach {
            if (it == "Ace") {
                total += if (total + 11 > 21) 1 else 11
            } else {
                total += cardWorth[it] ?: 0
            }
        }
        return total
    }

    fun bust() = playerTotal() > 21
}


class Game(val dealer: Dealer, val player: Player) {

    var playerBet = 0
    var progress = 0

    // Higher-order function + function type + returning value from lambda
    fun modifyBet(operation: (Int) -> Int) {
        playerBet = operation(playerBet)
    }

    fun play(): Boolean {
        while (true) {
            println("Would you like to hit? (hit/stand)")
            val choice = readLine()!!.lowercase()

            return when (choice) {
                "hit" -> {
                    println("You drew: ${player.getCard()}")
                    println("Your new total is ${player.playerTotal()}")
                    true
                }
                "stand" -> false
                else -> {
                    println("Invalid.")
                    true
                }
            }
        }
    }

    fun dealerPlay(): Boolean {
        return if (dealer.playerTotal() < 16) {
            println("Dealer hits and drew: ${dealer.getCard()}")
            true
        } else {
            println("Dealer stands.")
            false
        }
    }

    fun bet() {
        var valid = false
        while (!valid) {
            println("You have $${player.money}. How much do you bet?")
            readLine()?.let { // scope function let
                val betAmount = it.toInt()
                if (betAmount <= player.money) {
                    playerBet = betAmount
                    valid = true
                } else {
                    println("Not enough money.")
                }
            }
        }

        // Trailing lambda + implicit `it`
        modifyBet { it } // does nothing, but shows required concept
    }

    fun main() {
        bet()

        player.reset()
        dealer.reset()

        dealer.getCard()
        dealer.getCard()
        player.getCard()
        player.getCard()

        println("Dealer shows: ${dealer.hand[0]}")
        println("Your hand: ${player.hand}")
        println("Your total: ${player.playerTotal()}")

        var playerGo = true
        var dealerGo = true

        while (playerGo || dealerGo) {
            playerGo = play()
            dealerGo = dealerPlay()
        }

        println("Dealer total: ${dealer.playerTotal()}")
        println("Your total: ${player.playerTotal()}")

        when {
            player.bust() -> {
                println("You busted!")
                player.money -= playerBet
            }
            dealer.bust() -> {
                println("Dealer busted! You win!")
                player.money += playerBet
            }
            player.playerTotal() <= dealer.playerTotal() -> {
                println("Dealer wins")
                player.money -= playerBet
            }
            else -> {
                println("You win!")
                player.money += playerBet
            }
        }

        println("You now have $${player.money}")
        println("Play again? (y/n)")
        if (readLine()!!.lowercase() == "n") player.money = 0
    }
}


fun main() {
    val dealer = Dealer()
    val player = Player()
    val game = Game(dealer, player)

    while (player.money > 0) {
        game.main()
    }

    println("Game over!")
}
