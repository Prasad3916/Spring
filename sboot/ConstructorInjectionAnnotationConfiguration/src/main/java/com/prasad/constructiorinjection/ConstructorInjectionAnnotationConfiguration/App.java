package com.prasad.constructiorinjection.ConstructorInjectionAnnotationConfiguration;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
//import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args ) throws Exception
    {
//        System.out.println( "Hello World!" );
    	
//    	ApplicationContext ac=new ClassPathXmlApplicationContext("Spring.xml");
//    	Customer customer=(Customer)ac.getBean("customer");
//    	customer.customer();
    	
    	
//    	ApplicationContext ac=new AnnotationConfigApplicationContext(ConfigClass.class);
//    	Customer customer=ac.getBean(Customer.class);
//    	customer.getCustomer();
    	
    	ApplicationContext ac=new AnnotationConfigApplicationContext(ConfigClass.class);
    	Mobile bean = ac.getBean(Mobile.class);
//    	bean.getMobileProcessor(); 
    	System.out.println(bean);
    	
//    	ApplicationContext ac=new AnnotationConfigApplicationContext("com.prasad.constructiorinjection.ConstructorInjectionAnnotationConfiguration");
//    	Mobile mb=(Mobile)ac.getBean("mobile");
//    	mb.getMobileProcessor();
//    	((AutoCloseable) ac).close();
    }
}
