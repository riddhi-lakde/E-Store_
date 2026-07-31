package com.estore.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.estore.entity.Address;
import com.estore.service.AddressService;

@RestController
@RequestMapping("/address")
public class AddressController {

    @Autowired
    private AddressService addressService;

    // Save Address
    @PostMapping("/save")
    public Address saveAddress(@RequestBody Address address) {
        return addressService.saveAddress(address);
    }

    // Get All Addresses
    @GetMapping("/all")
    public Iterable<Address> getAllAddresses() {
        return addressService.getAllAddresses();
    }

    // Get Address By Id
    @GetMapping("/{id}")
    public Optional<Address> getAddressById(@PathVariable Long id) {
        return addressService.getAddressById(id);
    }

    // Update Address
    @PutMapping("/update")
    public Address updateAddress(@RequestBody Address address) {
        return addressService.updateAddress(address);
    }

    // Delete Address
    @DeleteMapping("/delete/{id}")
    public String deleteAddress(@PathVariable Long id) {
        addressService.deleteAddress(id);
        return "Address Deleted Successfully";
    }
}