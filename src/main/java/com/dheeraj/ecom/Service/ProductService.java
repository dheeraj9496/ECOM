package com.dheeraj.ecom.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dheeraj.ecom.Entity.Product;
import com.dheeraj.ecom.Repository.ProductRepo;

@Service
public class ProductService {

	@Autowired
	ProductRepo repo;

	// List<Product> products=new ArrayList<>( Arrays.asList(new
	// Product(101,"IPHONE",83000),
	// new Product(102,"Laptop",90000)));

	public List<Product> getProducts() {

		return repo.findAll();
	}

	public Product getProductById(int prodid) {

		return repo.findById(prodid).orElse(null);

	}

	public void addproduct(Product prod) {

		repo.save(prod);
	}

	public void deleteproduct(int prodid) {
		
		repo.deleteById(prodid);

	}

	public void updateprod(Product prod) {
		
		repo.save(prod);
	}

	public Product findProductById(int prodid) {

		return repo.findById(prodid).orElse(null);
	}

}
