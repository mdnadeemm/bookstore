package com.nadeem.bookstore.dto;

import com.nadeem.bookstore.entity.Author;

public record BookRequestDto(
        String title,
        Integer price,
        Long authorId
) {
}
