package com.ayda.bankify.service;

import com.ayda.bankify.entity.Customer;

import java.util.List;

public interface CustomerService {
    Customer createCustomer (Customer customer);
    Customer getCustomerById (Long id);
    List<Customer> getAllCustomer ();
    Customer updateCustomer (Long id ,Customer customer);

}
