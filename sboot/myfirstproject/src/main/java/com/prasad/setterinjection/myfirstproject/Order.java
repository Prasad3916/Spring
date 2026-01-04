package com.prasad.setterinjection.myfirstproject;

public class Order {

	private int productId;
	private String productName;
	private Customer customer;
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	@Override
	public String toString() {
		return "Order [productId=" + productId + ", productName=" + productName + ", customer=" + customer + "]";
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	
}

