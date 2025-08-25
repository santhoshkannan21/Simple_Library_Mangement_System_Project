package com.library.controller;

import com.library.model.Book;
import com.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173") // 👈 Allow React frontend to access APIs
@RestController
@RequestMapping("api/books")
public class BookController {

    @Autowired
    private BookService service;

    // ✅ GET all books
    @GetMapping
    public List<Book> getAllBooks() {
        return service.get();
    }

    // ✅ GET a single book by ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return service.getBookById(id);
    }

    // ✅ POST to add a new book
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        service.addBook(book);
        return book;
    }

    // ✅ PUT to update an existing book
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable int id, @RequestBody Book book) {
        Book existing = service.getBookById(id);
        if (existing != null) {
            book.setId(id);
            service.updateBook(book);
            return book;
        }
        return null; // or throw custom NotFound exception
    }

    // ✅ DELETE to remove a book
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable int id) {
        Book existing = service.getBookById(id);
        if (existing != null) {
            service.deleteBook(id);
        }
    }
}
