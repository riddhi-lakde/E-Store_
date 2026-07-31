package com.estore.request;

public class CreateOrderRequest {

    private String fullName;
    private String mobile;
    private String address;
    private String city;
    private String state;
    private String pincode;
    private String paymentMethod;

    public CreateOrderRequest() {
    }

    public CreateOrderRequest(String fullName, String mobile, String address,
                              String city, String state, String pincode,
                              String paymentMethod) {
        this.fullName = fullName;
        this.mobile = mobile;
        this.address = address;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
        this.paymentMethod = paymentMethod;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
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

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String toString() {
        return "CreateOrderRequest [fullName=" + fullName
                + ", mobile=" + mobile
                + ", address=" + address
                + ", city=" + city
                + ", state=" + state
                + ", pincode=" + pincode
                + ", paymentMethod=" + paymentMethod + "]";
    }
}