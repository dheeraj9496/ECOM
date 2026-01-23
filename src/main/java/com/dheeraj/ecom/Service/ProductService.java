package com.dheeraj.ecom.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.dheeraj.ecom.DTO.InventoryDTO;
import com.dheeraj.ecom.DTO.ProductInventoryDTO;
import com.dheeraj.ecom.Entity.Product;
import com.dheeraj.ecom.Repository.ProductRepo;

@Service
public class ProductService {

	@Autowired
	ProductRepo repo;
	
	@Autowired
	RestTemplate restTemplate;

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

	
	public void updateprodDTO(ProductInventoryDTO prod) {
		
		repo.save(prod);
	}
	
	
	public Product findProductById(int prodid) {


		return repo.findById(prodid).orElse(null);
	}
	
	
	public ProductInventoryDTO getProductWithInventory(int prodid) {
	    // 1. Fetch product from DB
	    Product product = repo.findById(prodid).orElse(null);
	    if (product == null) {
	        return null; // or throw custom exception
	    }

	    // 2. Call Inventory microservice
	    String inventoryServiceUrl = "http://localhost:9090/inventory/" + prodid; // adjust port if needed
	    int availableQuantity = 0;

	    try {
	        InventoryDTO inventory = restTemplate.getForObject(inventoryServiceUrl, InventoryDTO.class);
	        if (inventory != null) {
	            availableQuantity = inventory.getAvailableQuantity();
	            System.out.println("Inventory response: " + inventory.getAvailableQuantity());
	        }
	    } catch (Exception e) {
	        availableQuantity = 0; // fallback if Inventory service is down or prodid not found
	    }

	    // 3. Combine product + inventory into DTO
	    return new ProductInventoryDTO(
	        product.getProdid(),
	        product.getProdname(),
	        product.getProdprice(),
	        availableQuantity
	    );
	}

	public List<ProductInventoryDTO> getAllProductWithInventory() {
		
		List<Product> prod=repo.findAll();
		List<ProductInventoryDTO> dtoList= new ArrayList<>();
		
		for(Product p:prod) {
			
			String inventoryServiceUrl = "http://localhost:9090/inventory/" + p.getProdid(); // adjust port if needed
		    int availableQuantity = 0;
			
			
			try {
				InventoryDTO inventory = restTemplate.getForObject(inventoryServiceUrl, InventoryDTO.class);

	              if (inventory != null) {
	            	availableQuantity = inventory.getAvailableQuantity();
	            }

	        } catch (Exception e) {
	            // inventory service down or product not found
	        	availableQuantity = 0;
	        }
			
			ProductInventoryDTO res=new ProductInventoryDTO();
			res.setProdid(p.getProdid());
			res.setProdname(p.getProdname());
			res.setProdprice(p.getProdprice());
			res.setAvailableQuantity(availableQuantity);
			
			dtoList.add(res);
			
		}
		
		
		return dtoList;
		
		 
	}
	
	
	

	

}
