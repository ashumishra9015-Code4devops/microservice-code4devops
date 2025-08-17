package com.example.services;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.dao.CustomerRepository;
import com.example.dto.CustomerDTO;
import com.example.dto.CustomerUpdateDTO;
import com.example.entity.Customer;
import com.example.response.AddressResponse;
import com.example.response.CustomerResponse;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerRepository customerRepository;
	
	//case 1
	@Autowired
	private RestTemplate restTemplate;
	
	
	/* case 2
	private RestTemplate restTemplate;
	*/
	
	@Autowired
	private ModelMapper modelMapper;
	
	//case 1
	@Value("${address.service.base.url}")
	private String addressServiceBaseUrl;
	
	@Autowired
	private LoadBalancerClient loadBalancerClient;

	
	/* case 2
	public CustomerServiceImpl(@Value("${address.service.base.url}")  String addressServiceBaseUrl,RestTemplateBuilder restTemplateBuilder) {
		System.out.println("CONS Address Base URL =>>>>>>>>>>>>>>  "+addressServiceBaseUrl);
		this.restTemplate=restTemplateBuilder.rootUri(addressServiceBaseUrl).build();
	}
	*/
	
	@Override
	public Customer addCustomerDetails(CustomerDTO addCustomerDto) {
		// TODO Auto-generated method stub
		Customer custInsert= new Customer();
		custInsert.setKycId(addCustomerDto.getKycId());
		custInsert.setName(addCustomerDto.getName());
		custInsert.setEmail(addCustomerDto.getEmail());
		custInsert.setMobile(addCustomerDto.getMobile());
		return customerRepository.save(custInsert);
	}

	@Override
	public CustomerResponse viewCustomerById(Long id) {
		Customer customer = customerRepository.findById(id).get();
		//1- problem statement - resloved using modelmapper
		CustomerResponse customerResponse=modelMapper.map(customer, CustomerResponse.class);
		/*
		 * 1- problem statement
		CustomerResponse customerResponse=new CustomerResponse();
		customerResponse.setEmail(updatedCustomer.getEmail());
		customerResponse.setKycId(updatedCustomer.getKycId());
		customerResponse.setMobile(updatedCustomer.getMobile());
		customerResponse.setName(updatedCustomer.getName());	
		*/	
		/*
		 *
		AddressResponse addressResponse=restTemplate.getForObject("http://localhost:1011/address-service/api/view/"+id, AddressResponse.class);
		AddressResponse addressResponse=restTemplate.getForObject("http://localhost:1011/address-service/api/view/{id}", AddressResponse.class,id);
		*/
		
		//case 1
		//System.out.println("Address Base URL =>>>>>>>>>>>>>>  "+addressServiceBaseUrl);
		//AddressResponse addressResponse=restTemplate.getForObject(addressServiceBaseUrl+"/view/{id}", AddressResponse.class,id);
		
		/* case 2
		AddressResponse addressResponse=restTemplate.getForObject("/view/{id}", AddressResponse.class,id);
		*/
		
		/* this code use for to print port number when we use loadbacer
		ServiceInstance instance = loadBalancerClient.choose("ADDRESS-SERVICE");
		    if (instance != null) {
		        System.out.println("Chosen instance: " + instance.getHost() + ":" + instance.getPort());
		    }
		*/    
	    //AddressResponse addressResponse=restTemplate.getForObject("http://ADDRESS-SERVICE/address-service/api/view/{id}", AddressResponse.class,id);
		
		AddressResponse addressResponse=restTemplate.getForObject("/view/{id}", AddressResponse.class,id);
		customerResponse.setAddressResponse(addressResponse);
		return customerResponse;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	@Override
	public Customer updateCustomerDetails(Long kycId,CustomerUpdateDTO updateCustomerDto) {
		// TODO Auto-generated method stub
		    Customer customerUpdate = customerRepository.findById(kycId)
		    	    .orElseThrow(() -> new RuntimeException("Customer not found with kycId: " + kycId));
		    
		    customerUpdate.setName(updateCustomerDto.getName());
		    customerUpdate.setEmail(customerUpdate.getEmail());
		    customerUpdate.setMobile(customerUpdate.getMobile());
		    return customerRepository.save(customerUpdate);
	}
	
	@Override
	public String deleteCustomerDetails(Long customerId) {
		// TODO Auto-generated method stub
		if (customerRepository.existsById(customerId)) {
            customerRepository.deleteById(customerId);
            return "Customer deleted successfully";
        } else {
            return "Customer not found with ID: " + customerId;
        }
	}

	@Override
	public List<Customer> fetchCustomerDetails() {
		// TODO Auto-generated method stub
		return customerRepository.findAll();
	}

	@Override
	public Customer fetchCustomerDetailsBasedOnId(Long customerId) {
		// TODO Auto-generated method stub
		return customerRepository.findById(customerId)
				.orElseThrow(() -> new RuntimeException("Customer not found with id: " + customerId));
	}

	

	

}
