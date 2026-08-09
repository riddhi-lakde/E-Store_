package com.estore.exception;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.NoHandlerFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // =========================================================
    // User Exception
    // =========================================================

    @ExceptionHandler(UserException.class)
    public ResponseEntity<ErrorDetails> userExceptionHandler(
            UserException ex,
            WebRequest request) {

        ErrorDetails error = new ErrorDetails(
                ex.getMessage(),
                request.getDescription(false),
                LocalDateTime.now());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // =========================================================
    // Product Exception
    // =========================================================

    @ExceptionHandler(ProductException.class)
    public ResponseEntity<ErrorDetails> productExceptionHandler(
            ProductException ex,
            WebRequest request) {

        ErrorDetails error = new ErrorDetails(
                ex.getMessage(),
                request.getDescription(false),
                LocalDateTime.now());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // =========================================================
    // Category Exception
    // =========================================================

    @ExceptionHandler(CategoryException.class)
    public ResponseEntity<ErrorDetails> categoryExceptionHandler(
            CategoryException ex,
            WebRequest request) {

        ErrorDetails error = new ErrorDetails(
                ex.getMessage(),
                request.getDescription(false),
                LocalDateTime.now());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // =========================================================
    // Cart Exception
    // =========================================================

    @ExceptionHandler(CartException.class)
    public ResponseEntity<ErrorDetails> cartExceptionHandler(
            CartException ex,
            WebRequest request) {

        ErrorDetails error = new ErrorDetails(
                ex.getMessage(),
                request.getDescription(false),
                LocalDateTime.now());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // =========================================================
    // Cart Item Exception
    // =========================================================

    @ExceptionHandler(CartItemException.class)
    public ResponseEntity<ErrorDetails> cartItemExceptionHandler(
            CartItemException ex,
            WebRequest request) {

        ErrorDetails error = new ErrorDetails(
                ex.getMessage(),
                request.getDescription(false),
                LocalDateTime.now());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // =========================================================
    // Order Exception
    // =========================================================

    @ExceptionHandler(OrderException.class)
    public ResponseEntity<ErrorDetails> orderExceptionHandler(
            OrderException ex,
            WebRequest request) {

        ErrorDetails error = new ErrorDetails(
                ex.getMessage(),
                request.getDescription(false),
                LocalDateTime.now());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // =========================================================
    // Address Exception
    // =========================================================

    @ExceptionHandler(AddressException.class)
    public ResponseEntity<ErrorDetails> addressExceptionHandler(
            AddressException ex,
            WebRequest request) {

        ErrorDetails error = new ErrorDetails(
                ex.getMessage(),
                request.getDescription(false),
                LocalDateTime.now());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // =========================================================
    // Resource Not Found
    // =========================================================

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetails> resourceNotFoundHandler(
            ResourceNotFoundException ex,
            WebRequest request) {

        ErrorDetails error = new ErrorDetails(
                ex.getMessage(),
                request.getDescription(false),
                LocalDateTime.now());

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    // =========================================================
    // Login Failure
    // =========================================================

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorDetails> badCredentialHandler(
            BadCredentialsException ex,
            WebRequest request) {

        ErrorDetails error = new ErrorDetails(
                "Invalid Email or Password",
                request.getDescription(false),
                LocalDateTime.now());

        return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
    }

    // =========================================================
    // Access Denied (403)
    // =========================================================

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorDetails> accessDeniedHandler(
            AccessDeniedException ex,
            WebRequest request) {

        ErrorDetails error = new ErrorDetails(
                "Access Denied",
                request.getDescription(false),
                LocalDateTime.now());

        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }

    // =========================================================
    // Validation Exception
    // =========================================================

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDetails> validationExceptionHandler(
            MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(error -> error.getDefaultMessage())
                .orElse("Validation Error");

        ErrorDetails error = new ErrorDetails(
                message,
                "Validation Failed",
                LocalDateTime.now());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // =========================================================
    // Invalid URL
    // =========================================================

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<Object> noHandlerFoundException(
            NoHandlerFoundException ex) {

        Map<String, Object> body = new LinkedHashMap<>();

        body.put("timestamp", LocalDateTime.now());
        body.put("status", 404);
        body.put("message", "Endpoint Not Found");
        body.put("path", ex.getRequestURL());

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    // =========================================================
    // Generic Exception
    // =========================================================

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> globalExceptionHandler(
            Exception ex,
            WebRequest request) {

        ex.printStackTrace();

        ErrorDetails error = new ErrorDetails(
                ex.getMessage(),
                request.getDescription(false),
                LocalDateTime.now());

        return new ResponseEntity<>(
                error,
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
}