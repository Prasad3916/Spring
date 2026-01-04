package mysql.hybernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
//import org.hibernate.query.Query;
import jakarta.transaction.HeuristicMixedException;
import jakarta.transaction.HeuristicRollbackException;
import jakarta.transaction.RollbackException;
import jakarta.transaction.SystemException;
import mysql.hibernate.entity.EmployeeInfo;
public class App 
{
	@SuppressWarnings({ "removal", "unused" })
	public static void main( String[] args ) throws SecurityException, IllegalStateException, RollbackException, HeuristicMixedException, HeuristicRollbackException, SystemException
    {
        System.out.println( "Hello World!" );
        EmployeeInfo emp=new EmployeeInfo(); 
        emp.setId(1);
        emp.setName("P Bhavani Prasad");
        emp.setRole("JFSD");
        emp.setExperience(1);
        emp.setSalary(1000000);
        Configuration cfg=new Configuration();
        cfg.addAnnotatedClass(mysql.hibernate.entity.EmployeeInfo.class);
        cfg.configure("hibernate.cfg.xml");
        SessionFactory sf=cfg.buildSessionFactory();
        Session session=sf.openSession();
        Transaction t=session.beginTransaction();
//        EmployeeInfo empinfo = session.get(EmployeeInfo.class, 1);
//        productss.setBrand("Dell");
//        session.merge(productss);
//        session.remove(productss);
        session.persist(emp);
        t.commit();
//        Productss productss2 = session.find(Productss.class,1);
//        Productss productss3 = session.byId(Productss.class).load(2);
//        Productss  products4= session.byId(Productss.class).getReference(0);
//        System.out.println(productss);
//        System.out.println(productss2);
//        System.out.println(products4);
//        List<Productss> products = session.createQuery("from Productss", Productss.class).list();
//        List<String> products = session.createQuery("select p.name from Productss p", String.class).list();
        System.out.println(emp);
        session.close();
        sf.close(); 
    }
}
