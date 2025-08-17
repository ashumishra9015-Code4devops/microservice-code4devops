package com.example.services;

import java.util.List;

import com.example.dto.AddressDTO;
import com.example.dto.AddressUpdateDTO;
import com.example.entity.Address;

public interface CustomerAddressService {

	Address addCustomerAddress(AddressDTO addCustomerAddress);
	//Address modifyCustomerAddress(Long addressId,AddressUpdateDTO updateCustomerDto);
	//String deleteCustomerAddress(Long addressId);
	Address getCustomerAddressById(long id);
	List<Address> fetchCustomerDetails();
}
