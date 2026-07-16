package com.nadeem.bookstore.service;

import com.nadeem.bookstore.entity.Book;
import com.nadeem.bookstore.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository bookRepository){
        this.repository = bookRepository;
    }
    public Book createBook(Book book){
        if (book.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0");
        }
        return repository.save(book);
    }

    public List<Book> getAllBooks(){
        return repository.findAll();
    }
    public Book getBookById(Long id){
        return repository
                .findById(id)
                .orElseThrow(()-> new RuntimeException("Book not found"));
    }

}
