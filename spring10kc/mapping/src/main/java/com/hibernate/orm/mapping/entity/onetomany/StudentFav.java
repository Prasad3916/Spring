package com.hibernate.orm.mapping.entity.onetomany;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

@Entity
public class StudentFav {

	
	@Id
	private int id;
	private String name;
	private String qualification;
	
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name="stu_id" ,referencedColumnName = "id")
	private List<FavouriteSubject> fs;

	public StudentFav() {
		super();
	}

	public StudentFav(int id, String name, String qualification, List<FavouriteSubject> fs) {
		super();
		this.id = id;
		this.name = name;
		this.qualification = qualification;
		this.fs = fs;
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

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public List<FavouriteSubject> getFs() {
		return fs;
	}

	public void setFs(List<FavouriteSubject> fs) {
		this.fs = fs;
	}
	
	
}
