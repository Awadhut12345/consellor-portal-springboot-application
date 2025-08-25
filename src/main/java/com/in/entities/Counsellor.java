package com.in.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Counsellor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private int c_id;
    private String name;
    private String email;
    private int phne;
    private String password;
    
	public Counsellor() {
		super();
	}
	public Counsellor(int c_id, String name, String email, int phne, String password) {
		super();
		this.c_id = c_id;
		this.name = name;
		this.email = email;
		this.phne = phne;
		this.password = password;
	}
	public int getC_id() {
		return c_id;
	}
	public void setC_id(int c_id) {
		this.c_id = c_id;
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
	public int getphne() {
		return phne;
	}
	public void setphne(int phne) {
		this.phne = phne;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

}
