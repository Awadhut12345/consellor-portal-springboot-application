package com.in.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Enquiry {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)	
	private int id;
	private String name;
	private String email;
	private int phno;
	private String status;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getPhno() {
		return phno;
	}
	public void setPhno(int phno) {
		this.phno = phno;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Enquiry(int id, String name, String email, int phno, String status) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phno = phno;
		this.status = status;
	}
	public Enquiry() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

	
	
	
	
}
