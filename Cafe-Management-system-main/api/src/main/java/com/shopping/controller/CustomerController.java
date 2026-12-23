package com.shopping.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.shopping.model.Customer;
import com.shopping.service.CustomerService;

@CrossOrigin(origins = "${app.cors.allowed-origins:http://localhost:4200}")
@RestController
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @GetMapping(value = "/customer")
    public List<Customer> getCustomer() {
        return customerService.viewAllCustomers();
    }

    @PostMapping(value = "/addcustomer")
    public void addCustomer(@RequestBody Customer customer) {
        customerService.addCustomer(customer);
    }

    @PutMapping(value = "/updatecustomer")
    public void updateCustomer(@RequestBody Customer customer) {
        customerService.updateCustomer(customer);
    }

    @RequestMapping(method = RequestMethod.DELETE, value = "/deletecustomer/{id}")
    public void deleteCustomer(@PathVariable int id) {
        customerService.deleteCustomer(id);
    }

    // Credentials are sent in the request body, never in a URL path or query string.
    @PostMapping("/customers/login")
    public boolean customerLogin(@RequestBody Customer credentials) {
        return customerService.loginValidation(credentials.getUsername(), credentials.getPassword()) == 1;
    }
}
