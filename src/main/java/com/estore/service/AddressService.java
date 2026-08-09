package com.estore.service;

import java.util.List;

import com.estore.exception.AddressException;
import com.estore.request.AddressRequest;
import com.estore.request.UpdateAddressRequest;
import com.estore.response.AddressResponse;

public interface AddressService {

    AddressResponse saveAddress(
            String email,
            AddressRequest request)
            throws AddressException;

    List<AddressResponse> getAllAddresses(
            String email);

    AddressResponse getAddressById(
            Long id)
            throws AddressException;

    AddressResponse updateAddress(
            Long id,
            UpdateAddressRequest request)
            throws AddressException;

    void deleteAddress(
            Long id)
            throws AddressException;
}