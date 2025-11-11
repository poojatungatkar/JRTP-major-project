package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.CustomerDto;
import com.example.dto.ResetPwdDto;
import com.example.response.ApiResponse;
import com.example.service.CustomerService;

@RestController
@RequestMapping("/api")
public class CustomerController {

	@Autowired
	private CustomerService customerService;

	@PostMapping("/register")
	public ResponseEntity<ApiResponse<String>> saveCustomer(@RequestBody CustomerDto dto) {
	    ApiResponse<String> response = new ApiResponse<>();
	    
	    CustomerDto existingCustomer = customerService.getCustomer(dto.getEmail());
	    if (existingCustomer != null) {
	        response.setData("Duplicate Email");
	        response.setMsg("Duplicate registration is not allowed");
	        response.setStatus(409); // Use 409 Conflict for duplicates
	        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
	    }

	    boolean isRegistered = customerService.register(dto);
	    if (isRegistered) {
	        response.setData("Registration successful.");
	        response.setMsg("OK");
	        response.setStatus(201); // Use 201 Created for new resource creation
	        return new ResponseEntity<>(response, HttpStatus.CREATED);
	    } else {
	        response.setData("Registration failed.");
	        response.setMsg("Internal Server Error");
	        response.setStatus(500);
	        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}


	@PostMapping("/login")
	public ResponseEntity<ApiResponse<CustomerDto>> login(@RequestBody CustomerDto customerDto) {
		ApiResponse<CustomerDto> response = new ApiResponse<>();
		CustomerDto login = customerService.login(customerDto.getEmail(), customerDto.getPassword());
		if (login != null) {
			response.setData(login);
			response.setMsg("Login Sucess");
			response.setStatus(200);

			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			response.setData(null);
			response.setMsg("Invalid Credentials..");
			response.setStatus(500);

			return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
		}
	}

	@PostMapping("/resetPwd")
	public ResponseEntity<ApiResponse<String>> resetPwd(@RequestBody ResetPwdDto dto) {
		ApiResponse<String> response = new ApiResponse<>();

		boolean status = customerService.resetPwd(dto);

		if (status) {
			response.setData("Reset Pwd sucess");
			response.setMsg("Ok");
			response.setStatus(200);

			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			response.setData("Reset Pwd Failed");
			response.setMsg("Ok");
			response.setStatus(500);

			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/customer/{email}")
	public ResponseEntity<ApiResponse<CustomerDto>> getCustomer(@PathVariable String email) {
		ApiResponse<CustomerDto> response = new ApiResponse<>();

		CustomerDto customer = customerService.getCustomer(email);
		if (customer != null) {
			response.setData(customer);
			response.setMsg("Customer Fetch Sucessfully");
			response.setStatus(200);

			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			response.setData(null);
			response.setMsg("Customer Fetch Failed");
			response.setStatus(500);

			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
