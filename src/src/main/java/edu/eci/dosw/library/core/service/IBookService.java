package edu.eci.dosw.library.core.service;

import edu.eci.dosw.library.core.model.Book;

import java.util.List;

public interface IBookService {
    Book addBook(String title, String author, int totalCopies);
    List<Book> getAllBooks();
    Book getBookById(String bookId);
    boolean isBookAvailable(String bookId);
    void decreaseAvailableCopies(String bookId);
    void increaseAvailableCopies(String bookId);
    Book updateBookAvailability(String bookId, int newAvailableCopies);
}
