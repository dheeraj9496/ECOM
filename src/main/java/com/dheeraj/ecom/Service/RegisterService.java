package com.dheeraj.ecom.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dheeraj.ecom.Entity.Register;
import com.dheeraj.ecom.Repository.RegisterRepo;

@Service
public class RegisterService {
	
	@Autowired
	RegisterRepo regrepo;

	public void registration(Register registeruser) {
		// TODO Auto-generated method stub
		regrepo.save(registeruser);
		
	}
	
	public Register findUserByEmail(String email,String password) {
	Register validregistereduser=	regrepo.findByEmail(email);
	System.out.println(email);
	if(validregistereduser !=null && validregistereduser.getPassword().equals(password) ) {
	return validregistereduser;
	
	}
	else 
		return null;

}
}
