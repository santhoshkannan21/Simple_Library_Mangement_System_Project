package com.library.service;

import com.library.model.Book;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class BookService {

    @Autowired
    private BookRepository repo;

    public List<Book> get() {
        return repo.getAll();
    }

    public Book getBookById(int id) {
        return repo.getById(id);
    }

    public String addBook(Book book) {
        if (repo.exists(book.getBookName(), book.getBookAuthor())) {
            return "Book already exists!";
        }
        repo.add(book);
        return "Book added successfully.";
    }


    public void updateBook(Book book) {
        repo.update(book);
    }

    public void deleteBook(int id) {
        repo.delete(id);
    }
}
