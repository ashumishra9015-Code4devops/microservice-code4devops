package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.CustomerDTO;
import com.example.entity.Customer;
import com.example.response.CustomerResponse;
import com.example.services.CustomerService;

@RestController
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping(path = "/save")
    public ResponseEntity<Customer> addCustomerData(@RequestBody CustomerDTO customerDto) {
        Customer addedCustomer = customerService.addCustomerDetails(customerDto);
        return new ResponseEntity<>(addedCustomer, HttpStatus.CREATED);
    }
    @GetMapping(path = "view")
    public ResponseEntity<List<Customer>> fetchCustomerDetails() {
        List<Customer> customers = customerService.fetchCustomerDetails();
        return ResponseEntity.ok(customers);
    }
    @GetMapping(path = "view/{id}")
    public ResponseEntity<CustomerResponse> viewCustomerById(@PathVariable("id") Long id) {
    	CustomerResponse updatedCustomer = customerService.viewCustomerById(id);
        return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
    }
    /*
    @PutMapping(path = "update/{kycId}")
    public ResponseEntity<Customer> updateCustomerData(@PathVariable Long kycId,@RequestBody CustomerUpdateDTO customerUpdateDto) {
        Customer updatedCustomer = customerService.updateCustomerDetails(kycId, customerUpdateDto);
        return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
    }

    @DeleteMapping(path = "delete/{kycId}")
    public ResponseEntity<String> deleteCustomerData(@PathVariable Long kycId) {
        String message = customerService.deleteCustomerDetails(kycId);
        if (message.contains("successfully")) {
            return ResponseEntity.ok(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }
	*/
    
    
}
