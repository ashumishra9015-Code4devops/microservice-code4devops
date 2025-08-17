package com.example.services;

import java.util.List;
import java.util.Optional;

import com.example.dto.CustomerDTO;
import com.example.dto.CustomerUpdateDTO;
import com.example.entity.Customer;
import com.example.response.CustomerResponse;

public interface CustomerService {

	Customer addCustomerDetails(CustomerDTO customer);
	Customer updateCustomerDetails(Long customerId,CustomerUpdateDTO updateCustomerDto);
	String deleteCustomerDetails(Long customerId);
	List<Customer> fetchCustomerDetails();
	Customer fetchCustomerDetailsBasedOnId(Long customerId);
	CustomerResponse viewCustomerById(Long id);
}
