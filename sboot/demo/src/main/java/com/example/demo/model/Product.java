package com.example.demo.model;

import org.springframework.stereotype.Component;

@Component
public class Product {
	
	private int productId;
	private String productName;
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public void setProductPrice(int productPrice) {
		this.productPrice = productPrice;
	}
	private int productPrice;
	
	

	public int getProductId() {
		return productId;
	}
	public String getProductName() {
		return productName;
	}
	public int getProductPrice() {
		return productPrice;
	}
	public Product(){
		productId=0;
		productName="No Product Found";
		productPrice=0;
	}
	public Product(int productId,String prodcutName,int productPrice){
		this.productId=productId;
		this.productName=prodcutName;
		this.productPrice=productPrice;
	}
}
