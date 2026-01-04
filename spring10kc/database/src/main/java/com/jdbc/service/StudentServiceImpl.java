package com.jdbc.service;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.jdbc.entity.Student;

@Component 
public class StudentServiceImpl implements StudentService {
	
	private JdbcTemplate template;
	
	@Autowired
	private Student std;
	
	
	public Student getStd() {
		return std;
	}


	public void setStd(Student std) {
		this.std = std;
	}


	@Autowired
	public StudentServiceImpl(JdbcTemplate template) {
		super();
		this.template = template;
	}
	
	
	@Override
	public void collectInformationForInsert() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter name");
		String name = sc.nextLine();
		System.out.println("enter location");
		String loc = sc.nextLine();
		System.out.println("enter id");
		int id  = sc.nextInt();
		System.out.println("enter age");
		int age = sc.nextInt();
		
		std.setAge(age);
		std.setId(id);
		std.setLocation(loc);
		std.setName(name);
		
		int uniqueid=std.getId();
		String sname=std.getName();
		String sloc=std.getLocation();
		int sage=std.getAge();
		
		
        template.update("insert into studentinfo values (?,?,?,?)",uniqueid,sname,sage,sloc);
        
        
        System.out.println("inserted sucessfully");
        sc.close();

	}

}
