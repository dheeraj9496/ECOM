package com.dheeraj.ecom.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InventoryDTO {
	
	private int prodid;
	@JsonProperty("availableQuantity")
	private int availableQuantity;
	
	public InventoryDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public InventoryDTO(int prodid, int availableQuantity) {
		super();
		this.prodid = prodid;
		this.availableQuantity = availableQuantity;
	}

	public int getProdid() {
		return prodid;
	}

	public void setProdid(int prodid) {
		this.prodid = prodid;
	}

	public int getAvailableQuantity() {
		return availableQuantity;
	}

	public void setAvailableQuantity(int availableQuantity) {
		this.availableQuantity = availableQuantity;
	}

	@Override
	public String toString() {
		return "InventoryDTO [prodid=" + prodid + ", availableQuantity=" + availableQuantity + "]";
	}
	
	
	

}
