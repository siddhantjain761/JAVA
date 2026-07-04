package com.demo.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.DTO.CustomerDTO;
import com.demo.DTO.CustomerValidateDTO;
import com.demo.entity.Customer;
import com.demo.entity.CustomerAddress;
import com.demo.entity.CustomerIdentity;
//import com.simactivation.Entity.SimDetails;
import com.demo.Repository.AddressRepository;
import com.demo.Repository.CustomerIdentityRepository;
import com.demo.Repository.CustomerRepository;
//import com.dmeo.Repository.SimDetailsRepository;
import com.demo.Exception.CustomerNotValidationException;

@Service("customerservices")
@Transactional
public class CustomerService {

	
	@Autowired
	private CustomerIdentityRepository customerIdentityRepo;
	
	@Autowired
	private CustomerRepository customerRepo;
	
//	@Autowired
//	private SimDetailsRepository simDetailsRepo; 
	
	@Autowired
	private AddressRepository addressRepo;
	
	
	
	public String validate(CustomerValidateDTO dto) throws Exception{
		
		
		String firstName = dto.getFirstName();
		String lastName = dto.getLastName();
		
		
		String email = dto.getEmailAddress();
		
		
	   LocalDate date = dto.getDateOfbirth();
	   
		Optional<CustomerIdentity> optCustomerIdentiy = customerIdentityRepo.findByFirstNameLastNameAndEmail(firstName, lastName, email);
		
		if(optCustomerIdentiy.isEmpty()) {
			throw new Exception("Customer Not Available");
			//throw new  CustomerNotValidationException("Customer Not Available");
			 
		}
		
		if(!optCustomerIdentiy.get().getDateOfbirth().equals(date)) {
			throw new Exception("No request placed for you");
			//throw new  CustomerNotValidationException("No request placed for you");
		}

			
		return "VALID";
		
	}
}