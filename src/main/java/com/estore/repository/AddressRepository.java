package com.estore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.estore.entity.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Integer> {

}