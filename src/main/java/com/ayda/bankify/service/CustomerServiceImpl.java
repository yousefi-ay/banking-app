package com.ayda.bankify.service;

import com.ayda.bankify.entity.Account;
import com.ayda.bankify.entity.Customer;
import com.ayda.bankify.repository.CustomerRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


@Service
public class CustomerServiceImpl implements CustomerService{

    CustomerRepository customerRepository;

    @PersistenceContext
    EntityManager entityManager;

    @Autowired
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    public Customer createCustomer(Customer customer) {

        if (customer.getAccounts() != null) {
            for (Account account : customer.getAccounts()) {
                account.setCustomer(customer);
            }
        }
        entityManager.persist(customer);
        return customer;
    }

    @Override
    public Customer getCustomerById(Long id) {
       return customerRepository.findById(id).orElseThrow(()-> new RuntimeException("customer not found"));
    }


    @Override
    public List<Customer> getAllCustomer() {
        return customerRepository.findAll();
    }

    @Override
    @Transactional
    public Customer updateCustomer(Long id, Customer customer) {
        Customer updatedCustomer = getCustomerById(id);
        updatedCustomer.setEmail(customer.getEmail());
        updatedCustomer.setNationalId(customer.getNationalId());
        updatedCustomer.setFullName(customer.getFullName());
        entityManager.merge(updatedCustomer);
        return updatedCustomer;

    }
}
