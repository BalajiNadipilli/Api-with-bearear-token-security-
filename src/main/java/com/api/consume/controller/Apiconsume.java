package com.api.consume.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.api.consume.dto.Employee;
import com.api.consume.service.Apiservice;
@RestController
public class Apiconsume {

	 @Autowired
	    private Apiservice service;

	    @GetMapping("/detailsemployees")
	    public String fetchEmployees(@RequestHeader("Authorization") String authorizationHeader)
	    {
	        String token = authorizationHeader.replace("Bearer ", "");
	        return service.getEmployeesData(token);
	    }
	    
	    @PostMapping("/addemployee")
	    public ResponseEntity<String> addEmployees(@RequestHeader("Authorization") String authorizationHeader,@RequestBody Employee employee) {
	        String token = authorizationHeader.replace("Bearer ", "");
	        String response = service.PostEmployeesData(token, employee);
	        return ResponseEntity.status(HttpStatus.CREATED).body(response);    
	        
	    }
	    
	   
	    
	

}
