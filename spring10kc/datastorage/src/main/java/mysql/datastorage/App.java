package mysql.datastorage;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//import mysql.config.EntityConfig;
//import mysql.entity.Employee; 
import mysql.service.EmployeeServiceImpl;
public class App   
{
    public static void main( String[] args ) throws Exception
    {
        ApplicationContext ac=new ClassPathXmlApplicationContext("mysql/xmlfiles/Spring.xml");
        EmployeeServiceImpl bean = ac.getBean(EmployeeServiceImpl.class);
        Scanner sc=new Scanner(System.in);
        while(true) {
        	System.out.println("choose operation you want to perform[1-3]\n1.Insert\n2.Update\n3.Delete\n4.Retrive Emp By Id\n5.Retrive Employee\n6.Exit");
            int operation = sc.nextInt();
            switch(operation) {
            case 1:	
            	bean.infoForInsert();
                sc.close();
            	break;
            case 2: 
            	bean.infoForUpdate();
            	break;
            case 3:
            	bean.infoForDelete();
            	break;
            case 4:
            	bean.infoForGetEmpByID();
            	break;
            case 5:
            	bean.infoForGetEmp();
            	break;
            case 6:
            	System.out.println("Thank You Visit Again");
                ((AutoCloseable) ac).close();
                sc.close();
            	return;
            default:
            	System.out.println("!Invalid Opearation");
                ((AutoCloseable) ac).close();
            }
        }
    } 
} 
