package com.estore.service.impl;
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
