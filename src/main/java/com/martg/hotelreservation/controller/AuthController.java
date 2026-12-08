package com.martg.hotelreservation.controller;

import com.martg.hotelreservation.dto.request.RegisterUserRequest;
import com.martg.hotelreservation.dto.response.RegisterUserResponse;
import com.martg.hotelreservation.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponse> register( @Valid @RequestBody RegisterUserRequest request) {
        RegisterUserResponse response = service.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);

    }
    
}
