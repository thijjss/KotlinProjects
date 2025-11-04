package library.models

abstract class Person(val name: String) {
    abstract fun printDetails()
}

// User inherits Person
class User(name: String, val email: String) : Person(name) {
    override fun printDetails() {
        println("User: $name, Email: $email")
    }
}

// book class
data class Book(
    val title: String,
    val author: String,
    val year: Int,
    var isBorrowed: Boolean = false // default argument
)
