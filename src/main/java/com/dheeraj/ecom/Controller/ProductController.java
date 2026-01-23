package com.dheeraj.ecom.Controller;

import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.LoggerFactoryFriend;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.service.annotation.DeleteExchange;

import com.dheeraj.ecom.DTO.ProductInventoryDTO;
import com.dheeraj.ecom.Entity.Product;
import com.dheeraj.ecom.Service.ProductService;

@Controller
public class ProductController /* ~~(Could not parse as Java)~~> *//* ~~(Could not parse as Java)~~> */ {
	
	Logger logger = LoggerFactory.getLogger(ProductController.class);
	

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
	
	

	@RequestMapping("/product_list")
	@ResponseBody
	public List<Product> getProductList() {
		return prodservice.getProducts();

	}
	


	@RequestMapping("/product_list/{prodid}")
	@ResponseBody
	public Product getProducyById(@PathVariable int prodid) {

		return prodservice.getProductById(prodid);
	}

	@PostMapping("/addprod")
	public void addProduct(@ModelAttribute Product prod) {
		//String prodid=UUID.randomUUID().toString();
		//prod.setProdid(prodid);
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
	
	
	@PostMapping("/updateprodDTO")
	public void updateprodDTO(@ModelAttribute ProductInventoryDTO prod) {
		prodservice.updateprodDTO(prod);
	}

	@PostMapping("/Delete/{prodid}")
	public String deleteproduct(@PathVariable int prodid) {
		prodservice.deleteproduct(prodid);
		return "redirect:/product_list";
	}

	@GetMapping("/EditProd/{prodid}")
	public String showFormForUpdate(@PathVariable int prodid, Model model) {
		model.addAttribute("ProductInventoryDTO", this.prodservice.getProductWithInventory(prodid));

		return "EditProd";
	}
	
	
	@GetMapping("/productwithinventory/{prodid}")
	public ResponseEntity<ProductInventoryDTO> getProductWithInventory(@PathVariable int prodid) {
	    ProductInventoryDTO dto = prodservice.getProductWithInventory(prodid);
	    if (dto == null) {
	        return ResponseEntity.notFound().build();
	    }
	    return ResponseEntity.ok(dto);
	}

	@GetMapping("/productwithinventory")
	
	public ResponseEntity<List<ProductInventoryDTO>> getProductsWithInventory() {
	    return ResponseEntity.ok(prodservice.getAllProductWithInventory());
	}
	
	@GetMapping("/productwithinventorynew")
	public String getProductsWithInventory(Model model) {
	    List<ProductInventoryDTO> products = prodservice.getAllProductWithInventory();
	    model.addAttribute("Products", products);
	    logger.info("Products are dsiaplyed on UI" + products);
	    return "Product"; // Your Thymeleaf template
	}


	
}
