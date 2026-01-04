package com.hibernate.orm.mapping.manytomany;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
@Entity
public class Trainee {

	@Id
	private int id;
	private String name;
	private String location;
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(name="traine_course",joinColumns={@JoinColumn(name="trainee_id")},inverseJoinColumns = {@JoinColumn(name="course_id")})
	private Set<Course> courses;
	
	public Trainee() {
		super();
	}
	public Trainee(int id, String name, String location, Set<Course> courses) {
		super();
		this.id = id;
		this.name = name;
		this.location = location;
		this.courses = courses;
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
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Set<Course> getCourse() {
		return courses;
	}
	public void setCourse(Set<Course> course) {
		this.courses = course;
	}
}
