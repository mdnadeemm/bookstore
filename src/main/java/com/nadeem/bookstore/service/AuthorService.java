package com.nadeem.bookstore.service;

import com.nadeem.bookstore.dto.AuthorRequestDto;
import com.nadeem.bookstore.dto.AuthorResponseDto;
import com.nadeem.bookstore.entity.Author;
import com.nadeem.bookstore.exception.AuthorNotFoundException;
import com.nadeem.bookstore.mapper.AuthorMapper;
import com.nadeem.bookstore.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository repository;
    private final AuthorMapper mapper;

    public AuthorService(AuthorRepository repository, AuthorMapper mapper){
        this.repository = repository;
        this.mapper = mapper;
    }

    public AuthorResponseDto createAuthor(AuthorRequestDto request){
        Author author = mapper.toEntity(request);
        return mapper.toResponse(repository.save(author));
    }
    public AuthorResponseDto getAuthorById( Long id){
        Author author = repository.findById(id).orElseThrow(
                () -> new AuthorNotFoundException("Author not found")
        );
        return mapper.toResponse(author);
    }
    public List<AuthorResponseDto> getAllAuthors(){
        List<Author> authors = repository.findAll();
        return mapper.toResponseList(authors);
    }
    public AuthorResponseDto updateAuthor(Long id, AuthorRequestDto request){
        Author foundAuthor = repository.findById(id).orElseThrow(()-> new AuthorNotFoundException("Author not found"));

        foundAuthor.setName(request.name());
        return mapper.toResponse(repository.save(foundAuthor));

    }
    public void deleteAuthor(Long id){
        Author foundAuthor = repository.findById(id).orElseThrow(()-> new AuthorNotFoundException("Author not found"));
        repository.delete(foundAuthor);
    }

    public List<AuthorResponseDto> searchAuthors(String name){
       List<Author>  authors = repository.findByNameContainingIgnoreCase(name);
       return mapper.toResponseList(authors);
    }

}
