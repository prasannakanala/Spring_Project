package com.vilt.saraswati.controller;

import java.util.HashMap;
import java.util.LinkedHashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping
public class EntryController {
	
	@GetMapping
	public ResponseEntity<?> showView()
	{
		
		HashMap<String, String> endpoints = new LinkedHashMap<>();
		endpoints.put("Welcome To Cricket Tournament Management", "");
		endpoints.put("Register", "/auth/register");
        endpoints.put("Login", "/auth/login");
        
        return new ResponseEntity<>(endpoints,HttpStatus.OK);
        
	}

}
