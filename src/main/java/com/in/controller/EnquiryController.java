package com.in.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.in.entities.Enquiry;
import com.in.service.EnquiryService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@Controller
@RequestMapping("/enquiry")
public class EnquiryController {
	
	@Autowired
	private EnquiryService enquiryService;
		
	@PostMapping("/register")
	public boolean registerEnquiry(@RequestBody Enquiry enquiry) {
		 enquiryService.registerEnquiryService(enquiry);
		 return true;
	}
	

}
