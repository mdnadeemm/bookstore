package com.nadeem.bookstore.controller;

import com.nadeem.bookstore.dto.BookRequestDto;
import com.nadeem.bookstore.dto.BookResponseDto;
import com.nadeem.bookstore.entity.Book;
import com.nadeem.bookstore.repository.BookRepository;
import com.nadeem.bookstore.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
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
    public List<BookResponseDto> books(){
        return bookService.getAllBooks();
    }

    @GetMapping("{id}")
    public BookResponseDto getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    @PostMapping
    public BookResponseDto createBook(@Valid @RequestBody BookRequestDto request) {
        return bookService.createBook(request);
    }
    @PutMapping("{id}")
    public BookResponseDto updateBook(@PathVariable Long id, @Valid @RequestBody BookRequestDto request){
        return bookService.updateBook(id, request);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
         bookService.deleteBook(id);
         return ResponseEntity.noContent().build();
    }
    @GetMapping("/search")
    public List<BookResponseDto> searchBooks(@RequestParam String title){
        return bookService.searchBooks(title);
    }

}

