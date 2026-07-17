package com.nadeem.bookstore.mapper;

import com.nadeem.bookstore.dto.BookRequestDto;
import com.nadeem.bookstore.dto.BookResponseDto;
import com.nadeem.bookstore.entity.Book;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class BookMapper {

    public Book toEntity(BookRequestDto dto){
        Book book = new Book();
        book.setPrice(dto.price());
        book.setTitle(dto.title());
        return book;
    }
    public BookResponseDto toResponse(Book book){

        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getPrice(),
                book.getAuthor().getId()
        );
    }
    public List<BookResponseDto> toResponseList(List<Book> books){
        return books.stream().map(this::toResponse).toList();
    }
}
