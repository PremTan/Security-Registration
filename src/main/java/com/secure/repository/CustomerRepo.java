package com.secure.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.secure.entity.Customer;


public interface CustomerRepo extends JpaRepository<Customer, Integer>
{
	public Customer findByCname(String cname);
}
