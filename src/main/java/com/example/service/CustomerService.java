package com.example.service;

import com.example.dto.CustomerDto;
import com.example.dto.ResetPwdDto;
import com.example.entity.Customer;

public interface CustomerService {
		
	public boolean register(CustomerDto customerDto);
	
	public CustomerDto login (String email,String password);
	
	public boolean resetPwd(ResetPwdDto resetPwdDto);
	
	public CustomerDto getCustomer(String email);
	
	//update password is pending
}
