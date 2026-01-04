package com.hibernate.orm.mapping;


import com.hibernate.orm.mapping.entityimpl.ManyToManyConfig;
//import com.hibernate.orm.mapping.entityimpl.ManyToOneConfig;
//import com.hibernate.orm.mapping.entityimpl.OneToManyConfig;
//import com.hibernate.orm.mapping.entityimpl.OneToOneConfig;

public class App 
{
    public static void main( String[] args )
    {
//    		OneToOneConfig oto = new OneToOneConfig();
//    		oto.establishOneToOne();
    	
//    		OneToManyConfig otm = new OneToManyConfig();
//    		otm.establishOneToMany();
    	
//    		ManyToOneConfig mto=new ManyToOneConfig();
//    		mto.establishManyToOne();
    	
    			ManyToManyConfig mtm = new ManyToManyConfig();
    			mtm.establishManyToMany();
    			
    }
} 