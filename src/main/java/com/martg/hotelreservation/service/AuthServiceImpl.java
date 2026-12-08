package com.martg.hotelreservation.service;

import com.martg.hotelreservation.dto.request.RegisterUserRequest;
import com.martg.hotelreservation.dto.response.RegisterUserResponse;
import com.martg.hotelreservation.entity.User;
import com.martg.hotelreservation.repository.UserRepository;
import com.martg.hotelreservation.util.AuthMappers;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public RegisterUserResponse register(RegisterUserRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username is already taken");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email is already registered");
        }

        String hashedPassword =
                passwordEncoder.encode(request.getPassword());

        User user = AuthMappers.registerRequestMapper(request);
        user.setPasswordHash(hashedPassword);

        User savedUser = userRepository.save(user);

        return AuthMappers.registerResponseMapper(savedUser);

    }
}
