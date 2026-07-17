package com.nadeem.bookstore.dto;

import com.nadeem.bookstore.entity.Author;

public record BookResponseDto(
        Long id,
        String title,
        Integer price,
        Long authorId


) {
}
