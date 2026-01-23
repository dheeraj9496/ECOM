package com.dheeraj.ecom.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.dheeraj.ecom.Entity.Category;
import com.dheeraj.ecom.Repository.CategoryRepo;
import com.dheeraj.ecom.Service.CategoryService;

@Controller


public class CategoryController {
	@Autowired
	CategoryRepo catrepo;
	@Autowired
	CategoryService catservice;
	
	@RequestMapping("/admin/category")
	public String category() {
		return "admin/category";
		
	}

	
	
	@PostMapping("/addcategory")
	public String addcategory(@ModelAttribute Category category) {
		 catservice.addcategory(category);
		 return "redirect:/admin/category";
	}
	
	@GetMapping("/allcategory")
	public String getallcategory(Model model) {
		model.addAttribute("Categories",this.catservice.getallcategory());
	List<Category>allcat=	catservice.getallcategory();
	System.out.println(allcat);
		return "admin/category";
		
	}
	
	
	@PostMapping("/deletecategory/{catid}")
	public String deletecategory(@PathVariable int catid) {
		catservice.deletecat(catid);
		return "redirect:/allcategory";
	}
}
