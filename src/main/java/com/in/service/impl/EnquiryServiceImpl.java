package com.in.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.in.entities.Enquiry;
import com.in.repositories.EnquiryRepo;
import com.in.service.EnquiryService;

@Service
public class EnquiryServiceImpl implements EnquiryService {
	
	@Autowired
	private EnquiryRepo enquiryRepo;


	@Override
	public Enquiry registerEnquiryService(Enquiry enquiry) {
		return enquiryRepo.save(enquiry);
	}

	@Override
	public List<Enquiry> getAllEnquiriesService() {
		return null;
	}

	@Override
	public Enquiry EnquiryByIdService(int id) {
		return null;
	}

	@Override
	public Enquiry updateEnquiryByIdService(int id) {
		return null;
	}

}
