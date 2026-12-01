package com.flipkart.app.user.service;

import com.flipkart.app.user.dto.AuthResponse;
import com.flipkart.app.user.dto.LoginRequest;
import com.flipkart.app.user.dto.SignupRequest;
import com.flipkart.app.user.dto.UserDto;

import java.util.List;

/**
 * Service contract for user and authentication operations.
 */
public interface UserService {

    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);

    UserDto getCurrentUser(String email);

    List<UserDto> getAllUsers();

    UserDto getUserById(Long id);
}
