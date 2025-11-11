package com.example.mapper;
import org.modelmapper.ModelMapper;

import com.example.dto.CustomerDto;
import com.example.entity.Customer;

public class CustomerMapper
{
	
	public static final ModelMapper mapper=new ModelMapper();
	
	//convert to entity
	public static Customer convertToCustomer(CustomerDto dto)
	{
		return mapper.map(dto, Customer.class);
	}
	
	//convert to dto
	public static CustomerDto convertToDto(Customer customer)
	{
		return mapper.map(customer, CustomerDto.class);
	}
}
