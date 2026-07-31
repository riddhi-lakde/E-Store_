package com.estore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estore.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
		
		public User findByEmail(String email);

	}


=======

    User findByEmail(String email);

}
>>>>>>> c3f048b Added ProductController
