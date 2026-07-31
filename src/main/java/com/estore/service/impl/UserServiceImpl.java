package com.estore.service.impl;
<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.estore.entity.User;
import com.estore.repository.UserRepository;
import com.estore.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	private UserRepository userRepository;

	
	public UserServiceImpl(UserRepository userRepository) {
		
		this.userRepository=userRepository;
	
		
	}

	@Override
	public User findUserById(Long userId) {
		Optional<User> user=userRepository.findById(userId);
		
		if(user.isPresent()){
			return user.get();
		}
		return null;
	}

	@Override
	public List<User> findAll() {
		return userRepository.findAll();
	}

	

}
=======

import java.util.List;

import org.springframework.stereotype.Service;

import com.estore.entity.User;
import com.estore.repository.UserRepository;
import com.estore.request.LoginRequest;
import com.estore.request.RegisterUserRequest;
import com.estore.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User findUserById(Long userId) {
        return userRepository.findById(userId).orElse(null);
    }

    @Override
    public User registerUser(RegisterUserRequest request) {

        User existingUser = userRepository.findByEmail(request.getEmail());

        if (existingUser != null) {
            return null;
        }

        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setMobile(request.getMobile());

        return userRepository.save(user);
    }

    @Override
    public User loginUser(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail());

        if (user != null &&
                user.getPassword().equals(request.getPassword())) {

            return user;
        }

        return null;
    }

}
>>>>>>> c3f048b Added ProductController
