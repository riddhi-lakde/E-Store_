package com.estore.service;

import java.util.List;
import java.util.Optional;

import com.estore.entity.Address;

public interface AddressService {

    Address saveAddress(Address address);

    List<Address> getAllAddresses();

    Optional<Address> getAddressById(Long id);

    Address updateAddress(Long id, Address address);

    void deleteAddress(Long id);
}