package com.nadeem.bookstore.controller;

import com.nadeem.bookstore.dto.AuthorRequestDto;
import com.nadeem.bookstore.dto.AuthorResponseDto;

import com.nadeem.bookstore.entity.Author;
import com.nadeem.bookstore.exception.AuthorNotFoundException;
import com.nadeem.bookstore.repository.AuthorRepository;
import com.nadeem.bookstore.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/author")
public class AuthorController {

    private final AuthorService authorService;
    private  final AuthorRepository authorRepository;

    public AuthorController(AuthorService authorService, AuthorRepository authorRepository){
        this.authorService = authorService;
        this.authorRepository = authorRepository;

    }


    @PostMapping
    public AuthorResponseDto createAuthor(@Valid @RequestBody AuthorRequestDto request){
        return authorService.createAuthor(request);
    }

    @GetMapping
    public List<AuthorResponseDto> getAllAuthors(){
        return authorService.getAllAuthors();
    }

    @GetMapping("{id}")
    public Author getAuthorById(@PathVariable Long id){
        return authorRepository.findById(id).orElseThrow(() -> new AuthorNotFoundException("Author NOt found"));
    }


    @PutMapping("{id}")
    public AuthorResponseDto updateAuthor(@PathVariable Long id, @Valid @RequestBody AuthorRequestDto request){
        return authorService.updateAuthor(id, request);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long id){
        authorService.deleteAuthor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<AuthorResponseDto> searchAuthors(@RequestParam String name){
        return authorService.searchAuthors(name);
    }
}
