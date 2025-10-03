package org.example.service;

import org.example.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookService {
    List<Book> getAllBooks();
    Optional<Book> getBookById(Long id);
    List<Book> getBooksByAuthor(String author);
    List<Book> getBooksByTitleContaining(String title);
    List<Book> getBooksByIsbn(String isbn);
    Book saveBook(Book book);
    Book updateBook(Long id, Book bookDetails);
    void deleteBook(Long id);
}
