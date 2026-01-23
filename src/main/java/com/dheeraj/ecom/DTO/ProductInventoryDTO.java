package com.dheeraj.ecom.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ProductInventoryDTO {
	
	private int prodid;
    private String prodname;
    private double prodprice;
    @JsonProperty("availableQuantity")
    private int availableQuantity;
    
	public ProductInventoryDTO(int prodid, String prodname, double prodprice, int availableQuantity) {
		super();
		this.prodid = prodid;
		this.prodname = prodname;
		this.prodprice = prodprice;
		this.availableQuantity = availableQuantity;
	}

	public ProductInventoryDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getProdid() {
		return prodid;
	}

	public void setProdid(int prodid) {
		this.prodid = prodid;
	}

	public String getProdname() {
		return prodname;
	}

	public void setProdname(String prodname) {
		this.prodname = prodname;
	}

	public double getProdprice() {
		return prodprice;
	}

	public void setProdprice(double prodprice) {
		this.prodprice = prodprice;
	}

	public int getAvailableQuantity() {
		return availableQuantity;
	}

	public void setAvailableQuantity(int availableQuantity) {
		this.availableQuantity = availableQuantity;
	}

	@Override
	public String toString() {
		return "ProductInventoryDTO [prodid=" + prodid + ", prodname=" + prodname + ", prodprice=" + prodprice
				+ ", availableQuantity=" + availableQuantity + "]";
	}
    
	
    

}
