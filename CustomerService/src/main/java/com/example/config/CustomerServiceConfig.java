package com.example.config;

import org.modelmapper.ModelMapper;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class CustomerServiceConfig {
	
	/* case 2
		@Bean
		RestTemplate RestTemplate() {
			return new RestTemplate();
		}
	*/
	/*
	//case 1
	@LoadBalanced
	@Bean
	RestTemplate RestTemplate() {
		return new RestTemplate();
	}
	*/
	
	@Bean
	@LoadBalanced
	public RestTemplate restTemplate() {
	    RestTemplate restTemplate = new RestTemplate();
	    restTemplate.getInterceptors().add((request, body, execution) -> {
	        System.out.println("Calling URL >>>>>>>>>>>>>>>>>>>>>>>>>>> " + request.getURI());
	        return execution.execute(request, body);
	    });
	    return restTemplate;
	}

	@Bean
	ModelMapper modelMapper() {
		return new ModelMapper();
	}

}
