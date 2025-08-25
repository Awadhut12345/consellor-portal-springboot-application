package com.in.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.in.entities.Enquiry;

public interface EnquiryRepo extends JpaRepository<Enquiry, Integer> {

}
