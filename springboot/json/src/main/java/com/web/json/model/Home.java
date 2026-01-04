package com.web.json.model;

import org.springframework.stereotype.Component;

@Component
public class Home {

	private int id;
	private String quote;
	private String poetry;
	
	
	
	
	public Home() {
		super();
	}
	public Home(int id, String quote, String poetry) {
		super();
		this.id = id;
		this.quote = quote;
		this.poetry = poetry;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getQuote() {
		return quote;
	}
	public void setQuote(String quote) {
		this.quote = quote;
	}
	public String getPoetry() {
		return poetry;
	}
	public void setPoetry(String poetry) {
		this.poetry = poetry;
	}
	
	

	
	
	
}
