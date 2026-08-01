package com.estore.service;

import java.util.List;

import com.estore.entity.User;

public interface UserService {
	public User findUserById(Long userId) ;
	public List<User> findAll();
}


