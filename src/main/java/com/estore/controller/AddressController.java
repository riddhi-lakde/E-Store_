package com.estore.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.estore.request.AddressRequest;
import com.estore.request.UpdateAddressRequest;
import com.estore.response.AddressResponse;
import com.estore.service.AddressService;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    private final AddressService addressService;

    public AddressController(
            AddressService addressService) {

        this.addressService = addressService;
    }

    // =====================================================
    // CREATE ADDRESS
    // =====================================================

    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping
    public ResponseEntity<AddressResponse> saveAddress(

            Authentication authentication,

            @RequestBody AddressRequest request) {

        return ResponseEntity.ok(
                addressService.saveAddress(
                        authentication.getName(),
                        request));
    }

    // =====================================================
    // GET LOGGED-IN USER ADDRESSES
    // =====================================================

    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping
    public ResponseEntity<List<AddressResponse>> getAllAddresses(

            Authentication authentication) {

        return ResponseEntity.ok(
                addressService.getAllAddresses(
                        authentication.getName()));
    }

    // =====================================================
    // GET ADDRESS BY ID
    // =====================================================

    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping("/{id}")
    public ResponseEntity<AddressResponse> getAddressById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                addressService.getAddressById(id));
    }

    // =====================================================
    // UPDATE ADDRESS
    // =====================================================

    @PreAuthorize("hasRole('CUSTOMER')")
    @PutMapping("/{id}")
    public ResponseEntity<AddressResponse> updateAddress(

            @PathVariable Long id,

            @RequestBody UpdateAddressRequest request) {

        return ResponseEntity.ok(
                addressService.updateAddress(
                        id,
                        request));
    }

    // =====================================================
    // DELETE ADDRESS
    // =====================================================

    @PreAuthorize("hasRole('CUSTOMER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAddress(
            @PathVariable Long id) {

        addressService.deleteAddress(id);

        return ResponseEntity.ok(
                "Address deleted successfully");
    }
}