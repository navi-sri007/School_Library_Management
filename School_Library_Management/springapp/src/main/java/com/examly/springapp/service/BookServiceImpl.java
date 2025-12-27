package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepo repo;

    public Book addBook(Book book) {
        return repo.save(book);
    }

    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    public Book getBookById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Book updateBook(int id, Book book) {
        Book old = repo.findById(id).orElse(null);
        if (old != null) {
            old.setTitle(book.getTitle());
            old.setAuthor(book.getAuthor());
            old.setAvailable(book.isAvailable());
            old.setBookCategory(book.getBookCategory());
            return repo.save(old);
        }
        return null;
    }

    public List<Book> getBooksByCategoryName(String name) {
        return repo.findByBookCategory_CategoryName(name);
    }

    public List<Book> getBooksByTitle(String title) {
        return repo.findByTitle(title);
    }
}
