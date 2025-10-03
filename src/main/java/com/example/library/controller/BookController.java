package com.example.library.controller;

import com.example.library.model.Books;
import com.example.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    // Get all books
    @GetMapping("/all")
    public ResponseEntity<List<Books>> getAllBooks() {
        return bookService.getAllBooks();
    }

    // Get books by title
    @GetMapping("/title/{title}")
    public ResponseEntity<List<Books>> getBookByTitle(@PathVariable String title) {
        return bookService.getByTitle(title);
    }

    // Add a new book
    @PostMapping("/add")
    public ResponseEntity<String> addBook(@RequestBody Books book) {
        return bookService.addBook(book);
    }
    
    //Delete book by title
    @DeleteMapping("/delete/{title}")
    public ResponseEntity<String> deleteBookByTitle(@PathVariable String title) {
        return bookService.deleteByTitle(title);
    }
}
