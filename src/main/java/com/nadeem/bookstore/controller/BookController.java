package com.nadeem.bookstore.controller;

import com.nadeem.bookstore.entity.Book;
import com.nadeem.bookstore.repository.BookRepository;
import com.nadeem.bookstore.service.BookService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;


    public BookController(BookService service, BookRepository bookRepository){
        this.bookService = service;
    }

//    @PutMapping("/{id}")
//    public Book updateBook(
//            @PathVariable Long id,
//            @RequestBody Book book) {
//
//    }
//
//    @DeleteMapping("/{id}")
//    public void deleteBook(
//            @PathVariable Long id) {
//
//    }
//
    @GetMapping
    public List<Book> books(){
        return bookService.getAllBooks();
    }

    @GetMapping("{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    @PostMapping
    public Book createBook(@Valid @RequestBody Book book) {
        return bookService.createBook(book);
    }

}

