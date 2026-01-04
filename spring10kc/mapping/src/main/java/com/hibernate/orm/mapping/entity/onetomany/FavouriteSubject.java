package com.hibernate.orm.mapping.entity.onetomany;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class FavouriteSubject {

	@Id
	private int id;
	private String subjectName;
	private String description;
	
	public FavouriteSubject() {
		super();
	}
	
	public FavouriteSubject(int id, String subjectName, String description) {
		super();
		this.id = id;
		this.subjectName = subjectName;
		this.description = description;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getSubjectName() {
		return subjectName;
	}
	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
}
