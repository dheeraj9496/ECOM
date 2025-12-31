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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.service.annotation.DeleteExchange;

import com.dheeraj.ecom.Entity.Product;
import com.dheeraj.ecom.Service.ProductService;

@Controller
public class ProductController /* ~~(Could not parse as Java)~~> *//* ~~(Could not parse as Java)~~> */ {

	@Autowired
	ProductService prodservice;

	@RequestMapping("/")
	public String home() {
		return "Home";
	}
	
	@RequestMapping("/admin/index")
	public String home2() {
		return "admin/index";
	}
	
	

	@RequestMapping("/list")
	@ResponseBody
	public List<Product> getProductList() {
		return prodservice.getProducts();

	}

	@GetMapping("/product_list")
	public String ProductList(Model model) {
		model.addAttribute("Products", this.prodservice.getProducts());
		return "Product";

	}

	@RequestMapping("/product_list/{prodid}")
	@ResponseBody
	public Product getProducyById(@PathVariable int prodid) {

		return prodservice.getProductById(prodid);
	}

	@PostMapping("/addprod")
	public void addProduct(@ModelAttribute Product prod) {
		prodservice.addproduct(prod);
		System.out.println(prod);
	}

	@GetMapping("/addprod")
	public String addProduct() {
		return "AddProd";
	}

	@PostMapping("/updateprod")
	public void updateprod(@ModelAttribute Product prod) {
		prodservice.updateprod(prod);
	}

	@PostMapping("/Delete/{prodid}")
	public String deleteproduct(@PathVariable int prodid) {
		prodservice.deleteproduct(prodid);
		return "redirect:/product_list";
	}

	@GetMapping("/EditProd/{prodid}")
	public String showFormForUpdate(@PathVariable int prodid, Model model) {
		model.addAttribute("Product", this.prodservice.findProductById(prodid));

		return "EditProd";
	}

}
