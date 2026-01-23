package com.dheeraj.ecom.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.dheeraj.ecom.Entity.Register;
import com.dheeraj.ecom.Repository.RegisterRepo;
import com.dheeraj.ecom.Service.RegisterService;

@Controller
public class RegisterController {
	@RequestMapping("/register")
	public String register() {
		return "register";
		
	}
	
	
	@Autowired
	RegisterRepo regrepo;
	
	@Autowired
	RegisterService regservice;
	
	@PostMapping("/register")
	public void registration(@ModelAttribute("registeruser") Register registeruser) {
		regservice.registration(registeruser);
		
	}

}
