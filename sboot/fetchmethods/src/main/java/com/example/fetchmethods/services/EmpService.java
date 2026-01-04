package com.example.fetchmethods.services;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import com.example.fetchmethods.model.Employee;
@Service
//@Component optional @Service it has @Component annotation
public class EmpService {
	List<Employee> employees=new ArrayList<>(Arrays.asList(
			new Employee("123","Prasad","JFSD"),
			new Employee("234","Manvith","CEO"),
			new Employee("345","Mokshith","Student"),
			new Employee("456","Venu","Politician"),
			new Employee("567","Lokesh","ChairMan")
			));
	public List<Employee> getEmployees(){
		return employees;
	}
	
	public Employee getEmployee(String eId) {
		return employees.stream()
				.filter(e->e.getEmpId()
						.equals(eId))
				.findFirst().get()
				;
	}
	
	public String addEmployee(Employee e) {
		employees.add(e);
		return new String("Employee Added Successfully");
	}
	
	public String deleteEmployee(String eId) {
		employees.remove(getEmployee(eId));
		return new String(eId+" Employee Deleted Successfully");
	}
	
	public String updateEmployee(Employee emp) {
		int i=employees.indexOf(employees.stream()
				.filter(e->e.getEmpId().equals(e.getEmpId()))
				.findFirst().get()
				);
		employees.set(i, emp);
		return "Updated";
	}
}
