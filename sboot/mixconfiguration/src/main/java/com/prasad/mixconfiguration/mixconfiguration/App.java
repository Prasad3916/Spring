package com.prasad.mixconfiguration.mixconfiguration;

import org.springframework.context.ApplicationContext;
//import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
    	ApplicationContext ac=new ClassPathXmlApplicationContext("Spring.xml");
    	Desktop desktop=(Desktop)ac.getBean("desktop");
    	desktop.desktop();
    }
}
 