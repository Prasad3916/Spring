package com.hibernate.orm.mapping.entityimpl;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
//import com.hibernate.orm.mapping.entity.manytoone.Mobiles;
//import com.hibernate.orm.mapping.entity.manytoone.Person;
import com.hibernate.orm.mapping.manytomany.Course;
import com.hibernate.orm.mapping.manytomany.Trainee;

public class ManyToManyConfig {

	public void establishManyToMany() {
			
		Set<Course> hashSet = new HashSet<>(Arrays.asList(
				new Course(105,"AutoCad",49000),
				new Course(106,"VLSI",72000),
				new Course(107,"AI",67000)
				));
		
		Trainee trainee = new Trainee(5,"Pavan","Germany",hashSet);
//		Course course = new Course(104,"AIML",43000);
//		Trainee t1=new Trainee(2,"Venu","Chennai",new HashSet<Course>());
//		Trainee t2=new Trainee(3,"Ameer","Hyderabad",new HashSet<Course>());
//		Trainee t3=new Trainee(4,"Subhash","Bengluru",new HashSet<Course>());
//		
//		t1.getCourse().add(course);
//		t2.getCourse().add(course);
//		t3.getCourse().add(course);
		
		Configuration cfg = new Configuration();
		cfg.addAnnotatedClass(Trainee.class);
		cfg.addAnnotatedClass(Course.class);
		cfg.configure();
		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction bt = ss.beginTransaction();
//		ss.persist(t1);
//		ss.persist(t2);
//		ss.persist(t3);
		ss.persist(trainee);
		bt.commit();
		ss.close();
		sf.close();
		System.out.println("All Set");
	}
}
