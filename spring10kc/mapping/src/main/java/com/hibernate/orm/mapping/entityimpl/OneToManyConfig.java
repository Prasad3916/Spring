package com.hibernate.orm.mapping.entityimpl;
import java.util.Arrays;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.hibernate.orm.mapping.entity.onetomany.FavouriteSubject;
import com.hibernate.orm.mapping.entity.onetomany.StudentFav;
public class OneToManyConfig {
		public void establishOneToMany() {
			List<FavouriteSubject> fs=Arrays.asList(
					new FavouriteSubject(101, "maths", "problems on mathematics"),
					new FavouriteSubject(102, "nmvc", "subject in btech 3rd sem"),
					new FavouriteSubject(103, "p and s", "subject in btech in 4th sem")
					);
			StudentFav student = new StudentFav();
			student.setId(1);
			student.setName("Pambi Bhavani Prasad");
			student.setQualification("Btech");
			student.setFs(fs); 
			Configuration cfg = new Configuration();
			cfg.addAnnotatedClass(FavouriteSubject.class); 
			cfg.addAnnotatedClass(StudentFav.class);
			cfg.configure();
			SessionFactory sf = cfg.buildSessionFactory();
			Session ss = sf.openSession();
			Transaction bt = ss.beginTransaction();
			ss.persist(student);
			bt.commit();
			ss.close();
			sf.close();
			System.out.println("All Set");
		}
}
