package mysql.service;

import java.util.Scanner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mysql.dao.Dao;
import mysql.entity.Employee;

@Component
public class EmployeeServiceImpl implements EmployeeService{
	 
	@Autowired
	 Dao dao;
	@Autowired
	Employee emp;
	
	Scanner sc=new Scanner(System.in);
	@Override
	public void infoForInsert() {
		System.out.println("Enter User Name");
		String name=sc.nextLine();
		System.out.println("Enter User Age");
		int age=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter User Location");
		String location=sc.nextLine();
		emp.setName(name);
		emp.setAge(age);
		emp.setLocation(location);
		dao.collectInfoForInsert(emp);
	}
	
	public void infoForUpdate() {
		int id=0;
		String fieldname="";
		try {
			System.out.println("Enter which field to update \n1.Name\n2.Age\n3.Location");
			int n=sc.nextInt();
			sc.nextLine();
			System.out.println("enter id for where to update ");
			id=sc.nextInt(); 
			
			if(n==1) {
				System.out.println("Enter User name to update");
				String name=sc.nextLine();
				emp.setName(name);
				fieldname="name";
			}
			else if(n==2) {
				System.out.println("Enter age to update");
				int age=sc.nextInt();
				emp.setAge(age);
				fieldname="age";
			}
			else if(n==3) {
				System.out.println("Enter location to update");
				String location=sc.nextLine();
				emp.setLocation(location);
				fieldname="location";
			}
			else {
				System.out.println("Invalid Input choose [1-3]");
				return;
			}
		}
		catch(Exception e) {
			System.out.println(e);
			return;
		}
		dao.collectInfoForUpdate(emp,id,fieldname);
	}
	
	public void infoForDelete() {
		System.out.println("Enter Id to delete");
		int id=sc.nextInt();
		emp.setId(id);
		try {
			dao.collectInfoForDelete(emp);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

	@Override
	public void infoForGetEmpByID() {
		System.out.println("Enter Id To retrieve : ");
		int id = sc.nextInt();
		emp.setId(id);
		dao.collectInfoForEmpById(emp);
	}

	@Override
	public void infoForGetEmp() {
		dao.collectInfoForEmp(emp);
	}
}
