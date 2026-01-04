package com.example.fetchmethods.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.fetchmethods.model.Employee;
import com.example.fetchmethods.services.EmpService;
@RestController
public class EmpController {
	@Autowired
	private EmpService empService;
	public EmpService getEmpService() {
		return empService;
	}
	public void setEmpService(EmpService empService) {
		this.empService = empService;
	}
	@RequestMapping("employees")
	public List<Employee> getEmployees(){
		return empService.getEmployees();
	}
	
	@GetMapping("employees/{empId}")
	public Employee getEmployee(@PathVariable String empId) {
		return empService.getEmployee(empId);
	}
	
	@PostMapping("employee")
	public String addEmployee(@RequestBody Employee e) {
		return empService.addEmployee(e);
	}
	  
	@DeleteMapping("deleteEmployee/{empId}")
	public String deleteEmployee(@PathVariable String empId) {
		return empService.deleteEmployee(empId);
	}
	
	@PutMapping("updateEmp")
	public String updateEmployee(@RequestBody Employee e) {
		return empService.updateEmployee(e);
	}
}
