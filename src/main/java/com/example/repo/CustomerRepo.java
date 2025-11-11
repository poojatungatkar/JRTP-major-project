package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.Customer;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, Long>{

	public Customer findByEmailAndPassword(String email,String password);
	
	public Customer findByEmail(String email);
}
