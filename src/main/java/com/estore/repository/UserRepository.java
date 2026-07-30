package com.estore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estore.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
		
		public User findByEmail(String email);

	}


