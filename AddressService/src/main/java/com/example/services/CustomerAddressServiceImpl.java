package com.example.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dao.AddressRepository;
import com.example.dto.AddressDTO;
import com.example.dto.AddressUpdateDTO;
import com.example.entity.Address;

@Service
public class CustomerAddressServiceImpl implements CustomerAddressService {

	@Autowired
	private AddressRepository addressRepository;
	
	@Override
	public Address addCustomerAddress(AddressDTO insertDto) {
		// TODO Auto-generated method stub
		Address insertEntity=new Address();
		insertEntity.setAddrId(insertDto.getAddrId());
		insertEntity.setStreet(insertDto.getStreet());
		insertEntity.setCity(insertDto.getCity());
		insertEntity.setState(insertDto.getState());
		insertEntity.setPinCode(insertDto.getPinCode());
		
		return addressRepository.save(insertEntity);
	}
	
	@Override
	public List<Address> fetchCustomerDetails() {
		// TODO Auto-generated method stub
		return addressRepository.findAll();
	}

	@Override
	public Address getCustomerAddressById(long id) {
		// TODO Auto-generated method stub
		return addressRepository.findById(id).get();
	}
	
	
	/*

	@Override
	public Address modifyCustomerAddress(Long addressId, AddressUpdateDTO updateCustomerDto) {
		// TODO Auto-generated method stub
		Address updateCustomerAddressEntity=addressRepository.findById(addressId).orElseThrow(() -> new RuntimeException("Address not found with kycId: " + addressId));
		updateCustomerAddressEntity.setStreet(updateCustomerDto.getStreet());
		updateCustomerAddressEntity.setCity(updateCustomerDto.getCity());
		updateCustomerAddressEntity.setState(updateCustomerDto.getState());
		updateCustomerAddressEntity.setPinCode(updateCustomerDto.getPinCode());
		return addressRepository.save(updateCustomerAddressEntity);
	}

	@Override
	public String deleteCustomerAddress(Long addressId) {
		// TODO Auto-generated method stub
		if (addressRepository.existsById(addressId)) {
			addressRepository.deleteById(addressId);
            return "Customer deleted successfully";
        } else {
            return "Customer not found with ID: " + addressId;
        }
	}

	*/
	

	

}
