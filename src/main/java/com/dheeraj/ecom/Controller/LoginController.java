package com.dheeraj.ecom.Controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.dheeraj.ecom.Entity.Register;
import com.dheeraj.ecom.Service.RegisterService;

@Controller
public class LoginController {
	
	@Autowired
	RegisterService regservice;
	
	@RequestMapping("/login")
	public String login() {
		return "login";
	}
	
	@PostMapping("/logging")
	public String logging(@ModelAttribute Register register,Model m) {
		System.out.println(register);
		Register validuser=regservice.findUserByEmail(register.username,register.password);
		m.addAttribute("errormsg", "Username password mismatch");
		m.addAttribute("datetime",LocalDateTime.now().toString());
		
		if(validuser !=null)
			return "admin/index";
		else 
		return "login";
		
	}

}
