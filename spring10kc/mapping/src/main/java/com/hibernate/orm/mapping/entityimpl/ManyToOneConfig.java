package com.hibernate.orm.mapping.entityimpl;

import java.util.Arrays;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.hibernate.orm.mapping.entity.manytoone.Mobiles;
import com.hibernate.orm.mapping.entity.manytoone.Person;
public class ManyToOneConfig {
		public void establishManyToOne() {
			Person person = new Person(1,"Prasad","SD");
			List<Mobiles> mobiles=Arrays.asList(
					new Mobiles(101,"OnePlusNordCe3","True 5g Mobole",19000,person),
					new Mobiles(102,"VivoU20","4g Mobile under 13K",13000,person),
					new Mobiles(103,"VivoT35g","To Much Price",27000,person)
					);
			Configuration cfg = new Configuration();
			cfg.addAnnotatedClass(Mobiles.class);
			cfg.addAnnotatedClass(Person.class);
			cfg.configure();
			SessionFactory sf = cfg.buildSessionFactory();
			Session ss = sf.openSession();
			Transaction bt = ss.beginTransaction();
			mobiles.forEach(mobile->ss.persist(mobile));
			bt.commit();
			ss.close();
			sf.close();
			System.out.println("All Set");
		}
}
