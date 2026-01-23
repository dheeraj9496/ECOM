package com.dheeraj.ecom.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dheeraj.ecom.Entity.Category;
import com.dheeraj.ecom.Repository.CategoryRepo;

@Service
public class CategoryService {
	
	@Autowired
	CategoryRepo catrepo;

	public void addcategory(Category category) {
		// TODO Auto-generated method stub
		 catrepo.save(category);
	}

	public List<Category> getallcategory() {
		// TODO Auto-generated method stub
		return catrepo.findAll();
		
	}

	public void deletecat(int catid) {
		// TODO Auto-generated method stub
		catrepo.deleteById(catid);
		
	}
	
	

}
