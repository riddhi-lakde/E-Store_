package com.estore.entity;

import java.util.ArrayList;
import java.util.List;

import com.estore.user.domain.UserRole;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
	@Table(name = "users")
	public class User {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer userId;

	    private String firstName;

	    private String lastName;

	    private String email;

	    private String password;

	    private String mobileNumber;
	    
	    private UserRole role;

	    public User(Integer userId, String firstName, String lastName, String email, String password,
				String mobileNumber, UserRole role, List<Address> addresses, List<Rating> ratings,
				List<Review> reviews) {
			super();
			this.userId = userId;
			this.firstName = firstName;
			this.lastName = lastName;
			this.email = email;
			this.password = password;
			this.mobileNumber = mobileNumber;
			this.role = role;
			this.addresses = addresses;
			this.ratings = ratings;
			this.reviews = reviews;
		}

		public UserRole getRole() {
			return role;
		}

		public void setRole(UserRole role) {
			this.role = role;
		}

		public List<Rating> getRatings() {
			return ratings;
		}

		public void setRatings(List<Rating> ratings) {
			this.ratings = ratings;
		}

		public List<Review> getReviews() {
			return reviews;
		}

		public void setReviews(List<Review> reviews) {
			this.reviews = reviews;
		}

		@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	    private List<Address> addresses = new ArrayList<>();

	    @JsonIgnore
	    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL,orphanRemoval = true)
	    private List<Rating>ratings=new ArrayList<>();
	    
	    @JsonIgnore
	    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL,orphanRemoval = true)
	    private List<Review>reviews=new ArrayList<>();
	    
	    public User() {
	    }

	    public Integer getUserId() {
	        return userId;
	    }

	    public void setUserId(Integer userId) {
	        this.userId = userId;
	    }

	    public String getFirstName() {
	        return firstName;
	    }

	    public void setFirstName(String firstName) {
	        this.firstName = firstName;
	    }

	    public String getLastName() {
	        return lastName;
	    }

	    public void setLastName(String lastName) {
	        this.lastName = lastName;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getPassword() {
	        return password;
	    }

	    public void setPassword(String password) {
	        this.password = password;
	    }

	    public String getMobileNumber() {
	        return mobileNumber;
	    }

	    public void setMobileNumber(String mobileNumber) {
	        this.mobileNumber = mobileNumber;
	    }

	    public List<Address> getAddresses() {
	        return addresses;
	    }

	    public void setAddresses(List<Address> addresses) {
	        this.addresses = addresses;
	    }

}
