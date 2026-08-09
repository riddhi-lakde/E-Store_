package com.estore.service;

import java.util.List;

import com.estore.exception.UserException;
import com.estore.response.UserResponse;

public interface UserService {

    UserResponse findUserById(Long id) throws UserException;

    List<UserResponse> findAll();

    // Logged-in User
    UserResponse getProfile(String email);
    UserResponse findByEmail(String email);
}