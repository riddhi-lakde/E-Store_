package com.estore.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.estore.entity.User;
import com.estore.exception.UserException;
import com.estore.repository.UserRepository;
import com.estore.response.UserResponse;
import com.estore.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse findUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserException("User not found with id : " + id));

        return mapToResponse(user);
    }

    @Override
    public UserResponse findByEmail(String email) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new UserException(
                    "User not found");
        }

        return mapToResponse(user);
    }
    @Override
    public List<UserResponse> findAll() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    public UserResponse getProfile(String email) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new UserException("User not found");
        }

        return mapToResponse(user);
    }

    private UserResponse mapToResponse(User user) {

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setMobile(user.getMobile());
        response.setRole(user.getRole());

        return response;
    }

}