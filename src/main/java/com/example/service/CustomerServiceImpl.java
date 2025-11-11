package com.example.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dto.CustomerDto;
import com.example.dto.ResetPwdDto;
import com.example.entity.Customer;
import com.example.mapper.CustomerMapper;
import com.example.repo.CustomerRepo;

@Service
public class CustomerServiceImpl implements CustomerService
{

	@Autowired
	private CustomerRepo repo;
	
	@Autowired
	private SendEmail sendEmail;

	
	@Override
	public boolean register(CustomerDto customerDto) 
	{
		Customer customer = CustomerMapper.convertToCustomer(customerDto);
		String password=generatePassword();
		customer.setPassword(password);
		customer.setPwdUpdated("NO");

		Customer saveCustomer = repo.save(customer);
		Long cid=saveCustomer.getCustomerId();
		if(cid != null)
		{
			System.out.println("registration sucess..check your email Id for password");
			
			String sub="Your registration is sucess";
			String body="Welcome to E- Comm application. Your Temporary password is :"
						+password+"Change it after first login";
			
			sendEmail.sendPasswordToEmail(customerDto.getEmail(), sub, body);
			return true;
		}
		return false;
		
	}

	private String generatePassword() 
	{
		String chars="ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890@#4";
		Random random=new Random();
		StringBuffer password=new StringBuffer();
		int length=8;
		
		for(int i=0; i<length;i++)
		{
			password.append(chars.charAt(random.nextInt(chars.length())));
		}
		return password.toString();
	}

	@Override
	public CustomerDto login(String email, String password)
	{
		Customer customer = repo.findByEmailAndPassword(email, password);
		if(customer != null)
		{
			return CustomerMapper.convertToDto(customer);
		}
		return null;
	}

	@Override
	public boolean resetPwd(ResetPwdDto resetPwdDto)
	{
		Customer customer = repo.findByEmail(resetPwdDto.getEmail());
		
		if (customer != null) 
		{
			customer.setPassword(resetPwdDto.getNewPwd());
			customer.setPwdUpdated("YES");
			
			repo.save(customer);
			
			return true;
		}
		return false;
	}

	@Override
	public CustomerDto getCustomer(String email) { 
		Customer customer = repo.findByEmail(email);
		if (customer == null)
		{
			return null;
		}
		return 	CustomerMapper.convertToDto(customer);
	}

	
	

}
