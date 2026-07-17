package com.nadeem.bookstore.controller;

import com.nadeem.bookstore.dto.AuthorRequestDto;
import com.nadeem.bookstore.dto.AuthorResponseDto;

import com.nadeem.bookstore.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/author")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService){
        this.authorService = authorService;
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
    public AuthorResponseDto getAuthorById(@PathVariable Long id){
        return authorService.getAuthorById(id);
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
