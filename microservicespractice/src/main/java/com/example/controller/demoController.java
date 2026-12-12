package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.beans.demos;
import com.example.configuration.Configuration;

@RestController
public class demoController {
	
	@Autowired
	private Configuration con;
	
	@GetMapping("/demos")
	public demos retirevedemo() {
		
		
		return new demos(con.getMin(),con.getMax());
		//return new demos(1,1000);
	}

}
