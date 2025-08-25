package com.library.repository;

import com.library.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BookRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Reusable RowMapper for Book
    private final RowMapper<Book> bookMapper = (rs, rowNum) -> new Book(
            rs.getInt("id"),
            rs.getString("bookname"),
            rs.getString("bookauthor")
    );

    // Fetch all books
    public List<Book> getAll() {
        return jdbcTemplate.query("SELECT * FROM books", bookMapper);
    }

    // Fetch book by ID
    public Book getById(int id) {
        List<Book> result = jdbcTemplate.query(
                "SELECT * FROM books WHERE id = ?",
                new Object[]{id},
                bookMapper
        );
        return result.isEmpty() ? null : result.get(0);
    }

    // Check if book exists by name and author
    public boolean exists(String name, String author) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM books WHERE bookname = ? AND bookauthor = ?",
                Integer.class,
                name, author
        );
        return Optional.ofNullable(count).orElse(0) > 0;
    }

    // Add new book
    public int add(Book book) {
        return jdbcTemplate.update(
                "INSERT INTO books(bookname, bookauthor) VALUES (?, ?)",
                book.getBookName(), book.getBookAuthor()
        );
    }

    // Update existing book
    public int update(Book book) {
        return jdbcTemplate.update(
                "UPDATE books SET bookname = ?, bookauthor = ? WHERE id = ?",
                book.getBookName(), book.getBookAuthor(), book.getId()
        );
    }

    // Delete book by ID
    public int delete(int id) {
        return jdbcTemplate.update("DELETE FROM books WHERE id = ?", id);
    }
}
