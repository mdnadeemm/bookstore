package com.nadeem.bookstore.service;

import com.nadeem.bookstore.dto.BookRequestDto;
import com.nadeem.bookstore.dto.BookResponseDto;
import com.nadeem.bookstore.entity.Author;
import com.nadeem.bookstore.entity.Book;
import com.nadeem.bookstore.exception.AuthorNotFoundException;
import com.nadeem.bookstore.exception.BookNotFoundException;
import com.nadeem.bookstore.mapper.BookMapper;
import com.nadeem.bookstore.repository.AuthorRepository;
import com.nadeem.bookstore.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BookService {
    private final BookRepository bookRepository;
    private final BookMapper mapper;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, BookMapper bookMapper, AuthorRepository authorRepository){
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
        this.mapper = bookMapper;
    }
    public BookResponseDto createBook(BookRequestDto request){

        Author author = authorRepository.findById(request.authorId()).orElseThrow(()-> new AuthorNotFoundException("Author not found"));

        Book entity = mapper.toEntity((request));
        entity.setAuthor(author);
        Book savedBook = bookRepository.save(entity);

        return mapper.toResponse(savedBook);
    }

    public List<BookResponseDto> getAllBooks(){


        List<Book> allBooks = bookRepository.findAll();
        return mapper.toResponseList(allBooks);

    }
    public BookResponseDto getBookById(Long id){
        Book foundBook = bookRepository
                .findById(id)
                .orElseThrow(()-> new BookNotFoundException("Book not found"));
        return mapper.toResponse(foundBook);

    }
    public BookResponseDto updateBook(Long id, BookRequestDto request){
        Author author = authorRepository.findById(request.authorId()).orElseThrow(()-> new AuthorNotFoundException("Author not found"));
        Book existing = bookRepository.findById(id).orElseThrow( ()-> new BookNotFoundException("Book not found"));
        existing.setTitle(request.title());
        existing.setPrice(request.price());
        existing.setAuthor(author);
        return mapper.toResponse(bookRepository.save(existing));
    }
    public void deleteBook(Long id){
        Book exiting = bookRepository.findById(id).orElseThrow(()-> new BookNotFoundException("Book not found"));
        bookRepository.delete(exiting);

    }
    public List<BookResponseDto> searchBooks(String title){
        List<Book> foundBooks = bookRepository.findByTitleContainingIgnoreCase(title);
        return mapper.toResponseList(foundBooks);
    }

}
