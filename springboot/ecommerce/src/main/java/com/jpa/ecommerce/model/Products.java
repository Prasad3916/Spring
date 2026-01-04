package com.jpa.ecommerce.model;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
@Entity
public class Products {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;     
	private String name;
	private String brand; 
	private String category;
	private String description;
	private boolean available;
	private double price;
	private int quantity;
	@JsonFormat(shape = Shape.STRING,pattern="dd-MM-yyyy")
	private Date releaseDate;
	private String imageType;
	private String imageFileName;
	@Lob
	private byte[] imageBytes;
	public String getImageType() { 
		return imageType;
	}
	public void setImageType(String imageType) {
		this.imageType = imageType;
	}
	public String getImageFileName() {
		return imageFileName;
	}
	public void setImageFileName(String imageFileName) {
		this.imageFileName = imageFileName;
	}
	public byte[] getImageBytes() {
		return imageBytes;
	}
	public void setImageBytes(byte[] imageBytes) {
		this.imageBytes = imageBytes;
	}
	public Products() {
		super(); 
	}
	public Products( String name, String brand, String category, String desc, int quantity, boolean available,
			double price, Date releaseDate) {
		super();
		this.name = name;
		this.brand = brand;
		this.category = category;
		this.description = desc;
		this.quantity = quantity;
		this.available = available;
		this.price = price;
		this.releaseDate = releaseDate;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String desc) {
		this.description = desc;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public boolean isAvailable() {
		return available;
	}
	public void setAvailable(boolean available) {
		this.available = available;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	@JsonFormat
	public Date getReleaseDate() {
		return releaseDate;
	}
	@JsonFormat
	public void setReleaseDate(Date releaseDate) {
		this.releaseDate = releaseDate;
	}
}
