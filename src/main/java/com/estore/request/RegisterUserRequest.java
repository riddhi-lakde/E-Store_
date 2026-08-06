package com.estore.request;

import com.estore.enums.UserRole;

public class RegisterUserRequest {

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String mobile;
    private UserRole role;

    public UserRole getRole() {
		return role;
	}

	public void setRole(UserRole role) {
		this.role = role;
	}

	public RegisterUserRequest() {
    }

    public RegisterUserRequest(String firstName, String lastName,
                               String email, String password,
                               String mobile) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.mobile = mobile;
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

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    @Override
    public String toString() {
        return "RegisterUserRequest [firstName=" + firstName
                + ", lastName=" + lastName
                + ", email=" + email
                + ", mobile=" + mobile + "]";
    }
}