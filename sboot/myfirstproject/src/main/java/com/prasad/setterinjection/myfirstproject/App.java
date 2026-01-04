package com.prasad.setterinjection.myfirstproject;
//import org.springframework.core.io.ClassPathResource;
//import org.springframework.core.io.FileSystemResource;
//import org.springframework.beans.factory.BeanFactory;
//import org.springframework.beans.factory.xml.XmlBeanFactory;
//import org.springframework.core.io.Resource;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class App 
{
	public static void main( String[] args )
    {
//    	Resource r1=new FileSystemResource("C:\\Users\\pambi\\OneDrive\\Desktop\\SPRING\\myfirstproject\\src\\main\\java\\com\\prasad\\setterinjection\\myfirstproject\\configureMetaData.xml");
//    	BeanFactory br1=new XmlBeanFactory(r1);
//    	Customer bean1 = (Customer)br1.getBean("cus1");
//    	System.out.println(bean1);
//    	Resource r2=new ClassPathResource("com/prasad/setterinjection/myfirstproject/configureMetaData.xml");
//    	BeanFactory br2 = new XmlBeanFactory(r2);
//    	Customer bean2 = (Customer)br1.getBean("cus2");
//    	System.out.println(bean2);
    	ApplicationContext ac=new ClassPathXmlApplicationContext("com/prasad/setterinjection/myfirstproject/configureMetaData.xml");
//    	Customer bean1 =(Customer) ac.getBean("cus1");
//    	System.out.println(bean1);
//    	System.out.println(bean1.getList());
//    	System.out.println(bean1.getSet());
//    	System.out.println(bean1.getMap());
//    	System.out.println(bean1.getProperties());
//    	System.out.println("-----------------------");
//    	Customer bean2 =(Customer) ac.getBean("cus2");
//    	System.out.println(bean2);
//    	System.out.println("-----------------------");
//    	Customer bean3 =(Customer) ac.getBean("cus3");
//    	System.out.println(bean3);
    	Order bean =(Order) ac.getBean("ord");
    	System.out.println(bean);
    	System.out.println(bean.getCustomer());
    }
}
