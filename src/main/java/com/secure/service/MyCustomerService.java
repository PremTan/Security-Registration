package com.secure.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.secure.entity.Customer;
import com.secure.repository.CustomerRepo;

@Service
public class MyCustomerService implements UserDetailsService
{
	@Autowired
	private CustomerRepo custRepo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException 
	{
		Customer cust = custRepo.findByCname(username);
		
		return new User(cust.getCname(), cust.getPassword(), Collections.emptyList());
	
	}
}
