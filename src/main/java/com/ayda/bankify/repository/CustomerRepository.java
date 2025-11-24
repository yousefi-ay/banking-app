package com.ayda.bankify.repository;

import com.ayda.bankify.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {

    Optional<Customer> findByEmail (String email);
    Optional<Customer> findByNationalId(String nationalId);
    

}
