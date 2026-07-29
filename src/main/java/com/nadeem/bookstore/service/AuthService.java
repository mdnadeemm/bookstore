package com.nadeem.bookstore.service;

import com.nadeem.bookstore.dto.LoginRequestDto;
import com.nadeem.bookstore.dto.RegisterRequestDto;
import com.nadeem.bookstore.entity.User;
import com.nadeem.bookstore.exception.InvalidCredentialsException;
import com.nadeem.bookstore.exception.UserAlreadyExistsException;
import com.nadeem.bookstore.repository.UserRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthService(BCryptPasswordEncoder bCryptPasswordEncoder, UserRepository userRepository, JwtService jwtService){
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public void register(RegisterRequestDto request){

        User user = new User();
        if(userRepository.existsByUsername(request.username())){
            throw new UserAlreadyExistsException("User Already Exits");
        }
        user.setUsername(request.username());
        user.setPassword(
                bCryptPasswordEncoder.encode(request.password())
        );

        userRepository.save(user);
    }
    public String login(LoginRequestDto request){
        User user = userRepository.findByUsername(request.username()).orElseThrow(()-> new InvalidCredentialsException("Invalid username or password"));
        if(!bCryptPasswordEncoder.matches(request.password(), user.getPassword())){
            throw new InvalidCredentialsException("Invalid username or password");
        }
        return jwtService.generateToken(user);

    }

}
