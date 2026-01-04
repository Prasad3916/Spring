package com.jdbc.database;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.config.Entity;
import com.jdbc.entity.Student;
import com.jdbc.service.StudentServiceImpl;


public class App   
{
	public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        ApplicationContext ac= new AnnotationConfigApplicationContext(Entity.class);
        Student bean = ac.getBean(Student.class);
        System.out.println(bean);
        
        ApplicationContext context = new ClassPathXmlApplicationContext("com/xmlfiles/Spring.xml");
        StudentServiceImpl ssi = context.getBean(StudentServiceImpl.class);
        ssi.setStd(bean);
        ssi.collectInformationForInsert();

    }
}
