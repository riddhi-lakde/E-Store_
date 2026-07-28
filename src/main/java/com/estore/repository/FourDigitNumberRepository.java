package com.estore.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.estore.entity.FourDigitNumber;

@Repository
public interface FourDigitNumberRepository extends JpaRepository<FourDigitNumber, Integer> {

    // Find record by the numbers field
    FourDigitNumber findByNumbers(Integer numbers);

}