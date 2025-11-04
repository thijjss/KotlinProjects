package core

fun askForInput(prompt: String, validator: (String) -> Boolean): String {
    while (true) {
        print("$prompt: ")
        val input = readlnOrNull()?.trim()

        if (input == null) {
            println("invoer kan niet null zijn.")
            continue
        }

        if (validator(input)) return input
        else println("verkeerde input, probeer opnieuw")
    }
}

fun chooseDifficulty(default: Difficulty = Difficulty.medium): Difficulty {
    println("Selecteer difficulty:")
    println("1. Makkelijk")
    println("2. Gemiddeld")
    println("3. Moeilijk")

    print("je keuze (standaard: ${default.name}): ")
    val input = readlnOrNull()?.trim()

    return Difficulty.fromChoice(input)
}
