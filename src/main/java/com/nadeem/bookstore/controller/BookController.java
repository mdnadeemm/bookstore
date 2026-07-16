package com.nadeem.bookstore.controller;

import com.nadeem.bookstore.entity.Book;
import com.nadeem.bookstore.model.Book;
import com.nadeem.bookstore.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class BookController {

    private final BookService bookService;

    public BookController(BookService service){
        this.bookService = service;
    }

    @GetMapping("/books")
    public List<Book> books(){
        return books;
    }

    @GetMapping("/books/{id}")
    public Book getBook(@PathVariable Long id) {
        return
    }

    @PostMapping("/books")
    public Book createBook(@RequestBody Book book) {
        return bookService.createBook(book);
    }
    @PutMapping("/books/{id}")
    public Book updateBook(
            @PathVariable Long id,
            @RequestBody Book book) {

    }
    @DeleteMapping("/books/{id}")
    public void deleteBook(
            @PathVariable Long id) {

    }
}

