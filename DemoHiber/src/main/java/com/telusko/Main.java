package com.telusko;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
      DemoStudent s = new DemoStudent();
      //s.setsName("kirti");
      //s.setRollNo(102);
      //s.setaAge(98);
         DemoStudent s2 = null;

        SessionFactory sf = new Configuration().addAnnotatedClass(DemoStudent.class).configure().buildSessionFactory();//cfg.buildSessionFactory();
        Session session = sf.openSession();
       s = session.get(DemoStudent.class,101);
        Transaction transaction = session.beginTransaction();
      //session.persist(s);
      //transaction.commit();
     // s2 = session.load(DemoStudent.class,102);// fatch the data means finding data4


      //session.merge(s);// merge to even update or to create a new record
      session.remove(s);// we have seen merge,get and remove
      transaction.commit();
      session.close();
      sf.close();
      System.out.println(s);
    }
}