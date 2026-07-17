package com.nadeem.bookstore.service;

import com.nadeem.bookstore.dto.BookRequestDto;
import com.nadeem.bookstore.dto.BookResponseDto;
import com.nadeem.bookstore.entity.Book;
import com.nadeem.bookstore.exception.BookNotFoundException;
import com.nadeem.bookstore.mapper.BookMapper;
import com.nadeem.bookstore.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class BookService {
    private final BookRepository repository;
    private final BookMapper mapper;

    public BookService(BookRepository bookRepository, BookMapper bookMapper){
        this.repository = bookRepository;
        this.mapper = bookMapper;
    }
    public BookResponseDto createBook(BookRequestDto book){
        Book entity = mapper.toEntity((book));
        Book savedBook = repository.save(entity);

        return mapper.toResponse(savedBook);
    }

    public List<BookResponseDto> getAllBooks(){


        List<Book> allBooks = repository.findAll();
        return mapper.toResponseList(allBooks);

    }
    public BookResponseDto getBookById(Long id){
        Book foundBook = repository
                .findById(id)
                .orElseThrow(()-> new BookNotFoundException("Book not found"));
        return mapper.toResponse(foundBook);

    }
    public BookResponseDto updateBook(Long id, BookRequestDto request){
        Book existing = repository.findById(id).orElseThrow( ()-> new BookNotFoundException("Book not found"));
        existing.setTitle(request.title());
        existing.setPrice(request.price());
        return mapper.toResponse(repository.save(existing));
    }
    public void deleteBook(Long id){
        Book exiting = repository.findById(id).orElseThrow(()-> new BookNotFoundException("Book not found"));
        repository.delete(exiting);

    }
    public List<BookResponseDto> searchBooks(String title){
        List<Book> foundBooks = repository.findByTitleContainingIgnoreCase(title);
        return mapper.toResponseList(foundBooks);
    }

}
