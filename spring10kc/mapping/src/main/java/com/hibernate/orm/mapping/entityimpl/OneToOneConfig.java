package com.hibernate.orm.mapping.entityimpl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate.orm.mapping.entity.onetoone.Adhaar;
import com.hibernate.orm.mapping.entity.onetoone.Employee;

public class OneToOneConfig {

		public void establishOneToOne() {
			
			Adhaar ad=new Adhaar();
			ad.setId(101);
			ad.setAdhaar("226355906655");
			Employee emp=new Employee();
			emp.setId(1);
			emp.setName("Pambi Bhavani Prasad");
			emp.setRole("JFSD");
			emp.setAdhaar(ad);
			
			Configuration cfg = new Configuration();
			
			cfg.addAnnotatedClass(Adhaar.class);
			cfg.addAnnotatedClass(Employee.class);
			
			cfg.configure();
			
			SessionFactory sf = cfg.buildSessionFactory();
			Session ss = sf.openSession();
			Transaction bt = ss.beginTransaction();
			ss.persist(emp);
			bt.commit();
			ss.close();
			sf.close();
			System.out.println("All Set");
		}
	
	
}
