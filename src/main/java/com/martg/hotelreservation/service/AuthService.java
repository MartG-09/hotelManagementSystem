package com.martg.hotelreservation.service;

import com.martg.hotelreservation.dto.request.RegisterUserRequest;
import com.martg.hotelreservation.dto.response.RegisterUserResponse;

public interface AuthService {

    RegisterUserResponse register(RegisterUserRequest request);

}
