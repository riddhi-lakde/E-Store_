package com.estore.service;

import java.util.List;

import com.estore.entity.User;
<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git

public interface UserService {
	public User findUserById(Long userId) ;
	public List<User> findAll();
}
=======
import com.estore.request.LoginRequest;
import com.estore.request.RegisterUserRequest;

public interface UserService {

    List<User> findAll();

    User findUserById(Long userId);

    User registerUser(RegisterUserRequest request);

    User loginUser(LoginRequest request);

}
>>>>>>> c3f048b Added ProductController
