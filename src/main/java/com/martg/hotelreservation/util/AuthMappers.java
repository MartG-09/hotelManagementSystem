package com.martg.hotelreservation.util;

import com.martg.hotelreservation.dto.request.RegisterUserRequest;
import com.martg.hotelreservation.dto.response.RegisterUserResponse;
import com.martg.hotelreservation.entity.User;
import com.martg.hotelreservation.enums.UserRole;

public class AuthMappers {

    public static User registerRequestMapper(RegisterUserRequest request) {
        User user = new User();

        user.setFullName(request.getFullName());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setRole(UserRole.CUSTOMER);
        user.setActive(true);

        return user;
    }

    public static RegisterUserResponse registerResponseMapper(User user) {

        RegisterUserResponse response = new RegisterUserResponse();

        response.setFullName(user.getFullName());
        response.setUsername(user.getUsername());

        return response;
    }
}
