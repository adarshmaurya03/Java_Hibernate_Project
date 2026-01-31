package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void main(String[] args) {

        // Transient object
        Stu obj1 = new Stu(10, "Adarsh", 80);

        // Hibernate configuration
        Configuration conf = new Configuration();
        conf.configure("hibernate.cfg.xml");
        conf.addAnnotatedClass(Stu.class);

        // Session factory
        SessionFactory sf = conf.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // ✅ SAVE OBJECT (IMPORTANT)
        session.save(obj1);
        // OR session.persist(obj1);

        tx.commit();

        // Close resources
        session.close();
        sf.close();

        System.out.println("Data inserted successfully");
    }
}
