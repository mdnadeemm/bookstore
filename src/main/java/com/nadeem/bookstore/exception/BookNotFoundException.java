package com.nadeem.bookstore.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;


public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(String message){
        super(message);
    }
}
