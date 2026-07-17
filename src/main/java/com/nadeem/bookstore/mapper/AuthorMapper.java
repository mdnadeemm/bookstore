package com.nadeem.bookstore.mapper;

import com.nadeem.bookstore.dto.AuthorRequestDto;
import com.nadeem.bookstore.dto.AuthorResponseDto;
import com.nadeem.bookstore.entity.Author;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AuthorMapper {
    public Author toEntity(AuthorRequestDto request){
        Author author = new Author();
        author.setName(request.name());
        return author;

    }
    public AuthorResponseDto toResponse(Author author){
        return new AuthorResponseDto(
                author.getId(),
                author.getName()
        );
    }
    public List<AuthorResponseDto> toResponseList(List<Author> authors){
        return authors.stream().map(this::toResponse).toList();
    }

}
