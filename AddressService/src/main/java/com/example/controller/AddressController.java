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

import com.example.dto.AddressDTO;
import com.example.entity.Address;
import com.example.services.CustomerAddressService;

@RestController

public class AddressController {

	@Autowired
	private CustomerAddressService customerAddressService;
	
	@PostMapping("/save")
	public ResponseEntity<Address> addCustomerAddress(@RequestBody AddressDTO customerDto){		
		Address addCustomerAddress= customerAddressService.addCustomerAddress(customerDto);
		return new ResponseEntity<Address>(addCustomerAddress, HttpStatus.OK);
	}
	@GetMapping("view/{id}")
	public ResponseEntity<Address> addCustomerAddress(@PathVariable("id") int id){		
		Address addCustomerAddress= customerAddressService.getCustomerAddressById(id);
		return new ResponseEntity<Address>(addCustomerAddress, HttpStatus.OK);
	}
	@GetMapping(path = "view")
    public ResponseEntity<List<Address>> fetchCustomerDetails() {
        List<Address> customers = customerAddressService.fetchCustomerDetails();
        return ResponseEntity.ok(customers);
    }
	
	/*
	@PostMapping("/save")
	public ResponseEntity<Address> addCustomerAddress(@RequestBody AddressDTO customerDto){		
		Address addCustomerAddress= customerService.addCustomerAddress(customerDto);
		return new ResponseEntity<Address>(addCustomerAddress, HttpStatus.OK);
	}
	
	@PutMapping("/update/{addressId}")
	public ResponseEntity<Address> updateCustomerAddress(@PathVariable Long addressId, @RequestBody AddressUpdateDTO updateCustomerDto){
		Address updateCustomerAddress= customerService.modifyCustomerAddress(addressId, updateCustomerDto);
		return new ResponseEntity<Address>(updateCustomerAddress, HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{addressId}")
	public ResponseEntity<String> deleteCustomerAddress(@PathVariable Long addressId){
		String message=customerService.deleteCustomerAddress(addressId);
		if (message.contains("successfully")) {
            return ResponseEntity.ok(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
				
	}
	*/
}
