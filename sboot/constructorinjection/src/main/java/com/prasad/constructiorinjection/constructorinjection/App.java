package com.prasad.constructiorinjection.constructorinjection;
import org.springframework.context.ApplicationContext;
//import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
//        System.out.println( "Hello World!" );
    	ApplicationContext ac= new ClassPathXmlApplicationContext("com/prasad/constructiorinjection/constructorinjection/configMetaData.xml");
//    	Order ord=(Order)ac.getBean("ord");
//    	System.out.println(ord.getCustomer());
//    	System.out.println(ord);
    	
    	//annotation based configuration
    	Customer customer=(Customer)ac.getBean("customer");
    	System.out.println(customer);
//    	Order order=(Order)ac.getBean("order");
//    	System.out.println(order.orderMethod());
    	
    	
//		ApplicationContext ac=new AnnotationConfigApplicationContext(ConfigurationClass.class);
//    	ProductAnnotation pa=(ProductAnnotation)ac.getBean(ProductAnnotation.class);
//    	pa.getProduct();
//    	new ProductAnnotation().getProduct();
    	
    	
    	
    }
}
