package com.dheeraj.ecom.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dheeraj.ecom.DTO.ProductInventoryDTO;
import com.dheeraj.ecom.Entity.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer>{

	void save(ProductInventoryDTO prod);

	

}
