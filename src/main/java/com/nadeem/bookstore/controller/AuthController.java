package com.nadeem.bookstore.controller;

import com.nadeem.bookstore.dto.LoginRequestDto;
import com.nadeem.bookstore.dto.LoginResponseDto;
import com.nadeem.bookstore.dto.RegisterRequestDto;
import com.nadeem.bookstore.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }


    @PostMapping("/register")
    public void register(@Valid @RequestBody RegisterRequestDto request){
        authService.register(request);
    }
    @PostMapping("/login")
    public LoginResponseDto login(@Valid @RequestBody LoginRequestDto request){
        return new LoginResponseDto(authService.login(request));
    }
}
