package com.in.service;

import java.util.List;

import com.in.entities.Enquiry;

public interface EnquiryService {
	
	public Enquiry registerEnquiryService(Enquiry enquiry);
	
	public List<Enquiry> getAllEnquiriesService();
	
	public Enquiry EnquiryByIdService(int id);
	
	public Enquiry updateEnquiryByIdService(int id); 
	
	
	
	
	
	
	

}
