package com.ayda.bankify.controller;


import com.ayda.bankify.entity.Customer;
import com.ayda.bankify.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    CustomerService customerService;


    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<Customer>  createCustomer (@RequestBody Customer customer)

    {
        Customer saved = customerService.createCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById (@PathVariable Long id)
    {
        //Customer find = customerService.getCustomerById(id);
        //return ResponseEntity.status(HttpStatus.FOUND).body(find);
        return ResponseEntity.ok(customerService.getCustomerById(id));
    }


    @GetMapping
    public ResponseEntity<List<Customer>> getAll() {
        return ResponseEntity.ok(customerService.getAllCustomer());
    }

    @PutMapping("/{id}")
    public ResponseEntity <Customer> updateCustomer (@PathVariable Long id ,@RequestBody Customer updatedCustomer)
    {
        return ResponseEntity.ok(customerService.updateCustomer(id, updatedCustomer));

    }



}
