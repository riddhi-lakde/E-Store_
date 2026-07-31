package com.estore.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.estore.entity.User;
<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
import com.estore.service.UserService;
import com.estore.service.impl.UserServiceImpl;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    
//    @GetMapping
//    public List<User> getAllUsers() {
//        return userService.findAll();
//    }
    @GetMapping
    public ResponseEntity<?> getAll() {

        List<User> users = userService.findAll();

        if (users == null || users.isEmpty()) {
            return ResponseEntity.ok("No users found");
        }

        return ResponseEntity.ok(users);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getUserById(@PathVariable Long userId) {

        User user = userService.findUserById(userId);

        if (user == null) {
            return ResponseEntity.status(404)
                    .body("User not found");
        }

        return ResponseEntity.ok(user);
    }
=======
import com.estore.request.LoginRequest;
import com.estore.request.RegisterUserRequest;
import com.estore.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<?> getAll() {

        List<User> users = userService.findAll();

        if (users.isEmpty()) {
            return ResponseEntity.ok("No users found");
        }

        return ResponseEntity.ok(users);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getUserById(@PathVariable Long userId) {

        User user = userService.findUserById(userId);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found");
        }

        return ResponseEntity.ok(user);
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterUserRequest request) {

        User user = userService.registerUser(request);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Email already exists");
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest request) {

        User user = userService.loginUser(request);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid Email or Password");
        }

        return ResponseEntity.ok(user);
    }

>>>>>>> c3f048b Added ProductController
}