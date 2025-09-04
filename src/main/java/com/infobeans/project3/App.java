package com.infobeans.project3;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        StandardServiceRegistry registry=new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
    
        SessionFactory sessionfactory= new MetadataSources(registry).buildMetadata().buildSessionFactory();
       
        
        Session session=sessionfactory.openSession();
        System.out.println("hibernate is ready");
          
//        Transaction tx=session.beginTransaction();
//         Student s1=new Student();
//        s1.setName("deepika");
//        s1.setMarks(90);
//        s1.setEmail("dipu7@gmail.com");
//        
//        session.persist(s1);
     //   tx.commit();
//        Transaction tx1=session.beginTransaction();  
//        
//        Student obj=session.get(Student.class,1);
//        System.out.println(obj.getName());
//        
//        //update 
//        Student obj2=session.get(Student.class, 2);
//        
//        if(obj2!=null)
//        {
//        	
//        	obj2.setEmail("new@gmail.com");
//        	session.merge(obj2);
//        	System.out.println("updated");
//        }
//        else
//        {
//        	System.out.println("NOT found");
//        }
//        tx1.commit();
//        
//        Transaction tx2=session.beginTransaction();  
//        
//        session.remove(obj2);
//        tx2.commit();
        
        
        
        String hql = "FROM Student";
        Query<Student> query = session.createQuery(hql, Student.class);
        List<Student> students = query.getResultList();

        for(Student s : students){
            System.out.println(s.getId() + " " + s.getName() + " " + s.getMarks() + " " + s.getEmail());
        }
        
        
        String hql1 = "FROM Student s WHERE s.marks > 81";
        Query<Student> query1 = session.createQuery(hql1, Student.class);
        List<Student> students1 = query1.getResultList();

        for(Student s : students1){
            System.out.println(s.getName() + " - " + s.getMarks());
        }
        
        
        String hql4 = "SELECT MAX(s.marks) FROM Student s";
        Query<Integer> query4 = session.createQuery(hql4, Integer.class);
        Integer maxMarks = query4.getSingleResult();

        System.out.println("Max Marks: " + maxMarks);
        
//        String hql4 = "SELECT AVG(s.marks), MAX(s.marks), MIN(s.marks) FROM Student s";
//        Query<Object[]> query4 = session.createQuery(hql4, Object[].class);
//        Object[] result = query4.uniqueResult();
//
//        System.out.println("Avg Marks: " + result[0]);
//        System.out.println("Max Marks: " + result[1]);
//        System.out.println("Min Marks: " + result[2]);
        
        String hql5 = "FROM Student s ORDER BY s.marks desc";
        Query<Student> query5 = session.createQuery(hql5, Student.class);
        List<Student> students5 = query5.getResultList();

        for (Student s : students5) {
            System.out.println(s.getId() + " - " + s.getName() + " - " + s.getMarks());
        }
        
            
        
        
         session.close();
         sessionfactory.close();
    }
}
