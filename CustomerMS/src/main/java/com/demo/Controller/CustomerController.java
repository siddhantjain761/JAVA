package com.demo.Controller;

import java.util.HashMap;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.demo.DTO.CustomerDTO;
import com.demo.DTO.CustomerValidateDTO;
import com.demo.Exception.CustomerNotValidationException;
import com.demo.Service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {
	
	
	@Autowired
	private CustomerService customerService;
	
	@Autowired
	CustomerService custService;

	@Autowired
	RestTemplate template;
	
	@Autowired
	private DiscoveryClient client;
	
	
	
	/**
	 * 3RD CASE
	 * @param dto
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/validateDetails")
	public ResponseEntity<Object> validateDetails(@RequestBody @Valid CustomerValidateDTO dto ) throws Exception{
		
		
	
		String msg = customerService.validate(dto);
		
		HashMap<String,Object> hashmap = new HashMap<>();
		hashmap.put("data",msg);
		
	
		return ResponseEntity.ok(hashmap);
		
	}
	@GetMapping(value="/idproofvalidation",  produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Object> checkForIDProofAndActivate() throws Exception{
		
		//Object dataFromService =  customerService.validateIDProofAndActivate(customerDTO);
		
		//return ResponseEntity.ok(dataFromService);
		
		List<ServiceInstance> listOfFriendInstances = client.getInstances("Simms");
		String  SimUri = null;
		if (listOfFriendInstances != null && !listOfFriendInstances.isEmpty()) {
			SimUri = listOfFriendInstances.get(0).getUri().toString();
		}		
		@SuppressWarnings("unchecked")
		//List<Long> SimDetails=template.getForObject(SimUri+"/simcard/AvaliableSim", List.class);
		HashMap<String,Object> hashmap = new HashMap<>();
		hashmap.put("data",template.getForObject(SimUri+"/simcard/AvaliableSim",List.class));
		return ResponseEntity.ok(hashmap);
		//return  ResponseEntity.ok(SimDetails);
		
	}

}
	