package com.estore.controller;

import java.time.LocalDateTime;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.Authentication;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.bind.annotation.*;

import com.estore.config.JwtProvider;
import com.estore.entity.User;
import com.estore.enums.UserRole;
import com.estore.exception.UserException;
import com.estore.repository.UserRepository;
import com.estore.entity.Cart;
import com.estore.repository.CartRepository;

import com.estore.request.LoginRequest;
import com.estore.request.RegisterRequest;

import com.estore.response.AuthResponse;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;
    private final CartRepository cartRepository;

    private final AuthenticationManager authenticationManager;

    private final JwtProvider jwtProvider;

    public AuthController(
            UserRepository userRepository,
            CartRepository cartRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtProvider jwtProvider) {

        this.userRepository = userRepository;
        this.cartRepository = cartRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtProvider = jwtProvider;
    }

    /**
     * Register Customer
     */
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> registerUser(

            @Valid @RequestBody RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()) != null) {

            throw new RuntimeException(
                    "Email already exists.");
        }
        if (userRepository.findByMobile(request.getMobile()) != null) {
            throw new UserException("Mobile number already exists.");
        }

        User user = new User();

        user.setFirstName(request.getFirstName());

        user.setLastName(request.getLastName());

        user.setEmail(request.getEmail());

        user.setMobile(request.getMobile());

        user.setPassword(
                passwordEncoder.encode(request.getPassword()));

        user.setRole(UserRole.CUSTOMER);

        user.setCreatedAt(LocalDateTime.now());

        User savedUser = userRepository.save(user);

        Cart cart = new Cart();

        cart.setUser(savedUser);
        cart.setCreatedTime(LocalDateTime.now());
        cart.setTotalItems(0);
        cart.setTotalPrice(0);
        cart.setTotalDiscountedPrice(0);
        cart.setDiscount(0);

        cartRepository.save(cart);
        Authentication authentication =
                authenticationManager.authenticate(

                        new UsernamePasswordAuthenticationToken(

                                request.getEmail(),

                                request.getPassword()));

        String token =
                jwtProvider.generateToken(authentication);

        AuthResponse response = new AuthResponse();

        response.setSuccess(true);

        response.setMessage(
                "Registration Successful");

        response.setRole(user.getRole().name());

        response.setToken(token);

        return new ResponseEntity<>(
                response,
                HttpStatus.CREATED);
    }

    /**
     * Login
     */
    
    @GetMapping("/test")
    public String test() {
        System.out.println("TEST API CALLED");
        return "AUTH CONTROLLER WORKING";
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(

            @Valid @RequestBody LoginRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(

                        new UsernamePasswordAuthenticationToken(

                                request.getEmail(),

                                request.getPassword()));

        String token =
                jwtProvider.generateToken(authentication);

        User user =
                userRepository.findByEmail(request.getEmail());

        AuthResponse response = new AuthResponse();

        response.setSuccess(true);

        response.setMessage("Login Successful");

        response.setRole(user.getRole().name());

        response.setToken(token);

        return ResponseEntity.ok(response);
    }
}