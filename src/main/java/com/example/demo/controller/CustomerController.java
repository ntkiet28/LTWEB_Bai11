package com.example.demo.controller;

import com.example.demo.model.Customer;
import com.example.demo.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Optional;

@Controller
public class CustomerController {
    
    @Autowired
    private CustomerRepository customerRepository;

    @GetMapping("/hello")
    public String hello() {
        return "dashboard";
    }

    @GetMapping("/customer/all")
    @ResponseBody
    public ResponseEntity<List<Customer>> getCustomerList() {
        List<Customer> customers = customerRepository.findAll();
        return ResponseEntity.ok(customers);
    }

    @GetMapping("/customer/{code}")
    @ResponseBody
    public ResponseEntity<Customer> getCustomerByCode(@PathVariable("code") String code) {
        Optional<Customer> customer = customerRepository.findByCode(code);
        if (customer.isPresent()) {
            return ResponseEntity.ok(customer.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}