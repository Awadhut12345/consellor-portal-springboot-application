package com.in.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.in.entities.Counsellor;
import com.in.service.CounsellorService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/counsellor")
public class ConusellorController {

	@Autowired
	private CounsellorService counsellorService;

	@PostMapping("/register")
	public boolean registerCounsellor(@RequestBody Counsellor counsellor) {
		return counsellorService.registerCounsellorService(counsellor);
	}
	
//	@PostMapping("/login")
//	public Counsellor loginCounsellor(@RequestBody Counsellor request) {
//		return counsellorService.loginCounsellorService(request);
//	}



}
