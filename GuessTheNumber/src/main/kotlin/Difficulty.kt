package core

enum class Difficulty(val range: IntRange) {
    Easy(1..20),
    Medium(1..50),
    Hard(1..100);

    companion object {
        fun fromChoice(choice: String?): Difficulty = when (choice?.lowercase()) {
            "1", "Easy" -> Easy
            "2", "Medium" -> Medium
            "3", "hard" -> Hard
            else -> Medium
        }
    }
}
