package com.dheeraj.ecom.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dheeraj.ecom.Entity.Register;

public interface RegisterRepo  extends JpaRepository<Register, Integer>{

	Register findByEmail(String email);
	
	

}
