package com.estore.request;

public class UpdateProfileRequest {

    private String firstName;
    private String lastName;
    private String mobile;
    private String address;
    private String city;
    private String state;
    private String pincode;

    public UpdateProfileRequest() {
    }

    public UpdateProfileRequest(String firstName, String lastName,
                                String mobile, String address,
                                String city, String state,
                                String pincode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.mobile = mobile;
        this.address = address;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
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

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    @Override
    public String toString() {
        return "UpdateProfileRequest [firstName=" + firstName
                + ", lastName=" + lastName
                + ", mobile=" + mobile
                + ", address=" + address
                + ", city=" + city
                + ", state=" + state
                + ", pincode=" + pincode + "]";
    }
}