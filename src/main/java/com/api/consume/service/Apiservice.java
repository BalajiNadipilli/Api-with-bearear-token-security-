package com.api.consume.service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.api.consume.dto.Employee;

@Service
public class Apiservice {

	private final RestTemplate restTemplate = new RestTemplate();

    private final String baseUrl = "http://localhost:8181"; 

    public String getEmployeesData(String jwtToken) {
        String url = baseUrl+"/employeesdata";
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(jwtToken); // Sets "Authorization: Bearer <token>"
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<String> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                String.class
        );
        return response.getBody();
    }


    public String PostEmployeesData(String jwtToken,Employee employee) {
        String url = baseUrl+"/employee";
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(jwtToken);   
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Employee> entity = new HttpEntity<>(employee, headers);
        ResponseEntity<String> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                String.class
        );
        return response.getBody();
    }


}
