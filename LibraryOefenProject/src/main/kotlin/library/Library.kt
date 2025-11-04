package library

import library.models.Book
import library.models.User

class Library {
    private val books = mutableListOf<Book>()
    private val users = mutableListOf<User>()

    fun addBook(book: Book) {
        books.add(book)
    }

    fun addUser(user: User) {
        users.add(user)
    }

    // booklist (FP + lambda)
    fun listAvailableBooks() = books.filter { !it.isBorrowed }.forEach { println(it) }

    // books borrowed (null safety + named/default arguments)
    fun borrowBook(title: String, user: User? = null) {
        val book = books.find { it.title == title }
        book?.let {
            if (!it.isBorrowed) {
                it.isBorrowed = true
                println("${it.title} borrowed by ${user?.name ?: "Unknown user"}")
            } else {
                println("${it.title} is already borrowed")
            }
        } ?: println("Book not found")
    }

    // group books by author
    fun booksByAuthor(): Map<String, List<Book>> = books.groupBy { it.author }
}