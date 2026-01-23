package com.dheeraj.ecom.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Register {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	public int regid;
	public String username;
	public String email;
	public String password;
	public Long phonenumber;
	public String address;
	
	public Register(int regid, String username, String email, String password, Long phonenumber, String address) {
		super();
		this.regid = regid;
		this.username = username;
		this.email = email;
		this.password = password;
		this.phonenumber = phonenumber;
		this.address = address;
	}

	public Register() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getRegid() {
		return regid;
	}

	public void setRegid(int regid) {
		this.regid = regid;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Long getPhonenumber() {
		return phonenumber;
	}

	public void setPhonenumber(Long phonenumber) {
		this.phonenumber = phonenumber;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Register [regid=" + regid + ", username=" + username + ", email=" + email + ", password=" + password
				+ ", phonenumber=" + phonenumber + ", address=" + address + "]";
	}
	
	
	
	
	
}
