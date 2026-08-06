package com.estore.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.estore.entity.Address;
import com.estore.entity.User;
import com.estore.exception.AddressException;
import com.estore.exception.UserException;
import com.estore.repository.AddressRepository;
import com.estore.repository.UserRepository;
import com.estore.request.AddressRequest;
import com.estore.request.UpdateAddressRequest;
import com.estore.response.AddressResponse;
import com.estore.service.AddressService;

@Service
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public AddressServiceImpl(AddressRepository addressRepository,
                              UserRepository userRepository) {
        this.addressRepository = addressRepository;
        this.userRepository = userRepository;
    }

    @Override
    public AddressResponse saveAddress(AddressRequest request)
            throws AddressException {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new UserException("User not found"));

        Address address = new Address();

        address.setHouseNo(request.getHouseNo());
        address.setStreet(request.getStreet());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setCountry(request.getCountry());
        address.setPincode(request.getPincode());
        address.setMobile(request.getMobile());
        address.setUser(user);

        Address savedAddress = addressRepository.save(address);

        return mapToResponse(savedAddress);
    }

    @Override
    public List<AddressResponse> getAllAddresses() {

        return addressRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public AddressResponse getAddressById(Long id)
            throws AddressException {

        Address address = addressRepository.findById(id)
                .orElseThrow(() ->
                        new AddressException("Address not found"));

        return mapToResponse(address);
    }

    @Override
    public AddressResponse updateAddress(Long id,
                                         UpdateAddressRequest request)
            throws AddressException {

        Address address = addressRepository.findById(id)
                .orElseThrow(() ->
                        new AddressException("Address not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new UserException("User not found"));

        address.setHouseNo(request.getHouseNo());
        address.setStreet(request.getStreet());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setCountry(request.getCountry());
        address.setPincode(request.getPincode());
        address.setMobile(request.getMobile());
        address.setUser(user);

        Address updatedAddress = addressRepository.save(address);

        return mapToResponse(updatedAddress);
    }

    @Override
    public void deleteAddress(Long id)
            throws AddressException {

        Address address = addressRepository.findById(id)
                .orElseThrow(() ->
                        new AddressException("Address not found"));

        addressRepository.delete(address);
    }

    private AddressResponse mapToResponse(Address address) {

        AddressResponse response = new AddressResponse();

        response.setAddressId(address.getAddressId());
        response.setHouseNo(address.getHouseNo());
        response.setStreet(address.getStreet());
        response.setCity(address.getCity());
        response.setState(address.getState());
        response.setCountry(address.getCountry());
        response.setPincode(address.getPincode());
        response.setMobile(address.getMobile());

        return response;
    }
}