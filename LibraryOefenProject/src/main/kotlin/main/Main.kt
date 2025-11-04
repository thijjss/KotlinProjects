package main

import library.models.Book
import library.models.User
import library.Library

fun main() {
    val library = Library()

    // gebruikers
    val user1 = User(name = "henk", email = "henk@example.com")
    val user2 = User(name = "diederik", email = "diederik@example.com")
    library.addUser(user1)
    library.addUser(user2)

    // boeken
    val book1 = Book("Atomic Habits", "James Clear", 2018)
    val book2 = Book("The Hobbit", "J.R.R. Tolkien", 1937)
    val book3 = Book("Socratic Logic", "Peter Kreeft", 2004)

    library.addBook(book1)
    library.addBook(book2)
    library.addBook(book3)

    // geleende boeken
    library.borrowBook(title = "Atomic Habits", user = user1)
    library.borrowBook(title = "The Hobbit", user = user2)

    println("\nAvailable Books:")
    library.listAvailableBooks()

    println("\nBooks by Author:")
    library.booksByAuthor().forEach { (author, books) ->
        println("$author: ${books.map { it.title }}")
    }
}
