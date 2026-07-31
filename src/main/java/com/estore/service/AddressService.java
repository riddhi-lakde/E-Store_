package com.estore.service;

import java.util.Optional;

import com.estore.entity.Address;

public interface AddressService {

    Address saveAddress(Address address);

    Iterable<Address> getAllAddresses();

    Optional<Address> getAddressById(Long id);

    Address updateAddress(Address address);

    void deleteAddress(Long id);
}