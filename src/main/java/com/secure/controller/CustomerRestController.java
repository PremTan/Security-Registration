package com.secure.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.secure.entity.Customer;
import com.secure.repository.CustomerRepo;

@RestController
public class CustomerRestController
{
	@Autowired
	private CustomerRepo custRepo;
	
	@Autowired
	private PasswordEncoder pwdEncode;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@PostMapping("/register")
	public String registerCustomer(@RequestBody Customer cust)
	{
		String encodedPwd = pwdEncode.encode(cust.getPassword());
		cust.setPassword(encodedPwd);
		
		custRepo.save(cust);
		
		return "User Registration Successfull..";
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> loginCheck(@RequestBody Customer cust)
	{
		UsernamePasswordAuthenticationToken token = 
				new UsernamePasswordAuthenticationToken(cust.getCname(), cust.getPassword());
		try
		{
			Authentication authenticate = authenticationManager.authenticate(token);
			if(authenticate.isAuthenticated()){
				return new ResponseEntity<String>("Login SuccessFully..", HttpStatus.OK);
			}
		}
		catch(Exception e){
			return new ResponseEntity<String>("Invalid Credentials", HttpStatus.FORBIDDEN);
		}
		return new ResponseEntity<String>("Invalid Credentials", HttpStatus.FORBIDDEN);
	}
}
