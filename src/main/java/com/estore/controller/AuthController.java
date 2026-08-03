package com.estore.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.estore.request.LoginRequest;
import com.estore.request.RegisterUserRequest;
import com.estore.response.ApiResponse;
import com.estore.response.LoginResponse;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@PostMapping("/register")
	public ResponseEntity<ApiResponse> registerUser
	(@RequestBody RegisterUserRequest request)
	{
		ApiResponse response = new ApiResponse(
				"User Registeres Sucessfully", true);
		
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login (
			@RequestBody LoginRequest request) {
		
		LoginResponse response= new LoginResponse(); 
		
		response.setMessage("Login Successful");
		response.setToken("Dummy-JWT-Token");
		
		return ResponseEntity.ok(response);
		
	}

}
