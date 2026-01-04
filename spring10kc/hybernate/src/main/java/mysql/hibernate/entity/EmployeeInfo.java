package mysql.hibernate.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class EmployeeInfo {
	@Id
	private int id;
	private String name;
	private String role;
	private int experience;
	private double salary;
	public EmployeeInfo(int id, String name, String role, int experience, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.role = role;
		this.experience = experience;
		this.salary = salary;
	}
	public EmployeeInfo() {}
	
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
	
	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "EmployeeInfo [id=" + id + ", name=" + name + ", role=" + role + ", experience=" + experience
				+ ", salary=" + salary + "]";
	}

	
	
}
