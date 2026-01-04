package mysql.entity;

import org.springframework.stereotype.Component;

@Component
public class Employee {
	private int id;
	private int age;
	private String name;
	private String location ;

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


	public int getAge() {
		return age;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public void setAge(int age) {
		this.age = age;
	}


	public String getLocation() {
		return location;
	}




	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", location=" + location + "]";
	}
	
	


}
