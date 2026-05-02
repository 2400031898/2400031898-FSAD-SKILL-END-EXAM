package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration().configure();
        cfg.addAnnotatedClass(Project.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        session.beginTransaction();

        Project p = new Project(
                "Spring Boot Project",
                "Hibernate Integration",
                "2026-05-02",
                "Completed"
        );

        session.save(p);
        session.getTransaction().commit();

        System.out.println("Inserted ID: " + p.getId());

        Project p2 = session.get(Project.class, p.getId());

        System.out.println("\nProject Details:");
        System.out.println(p2.getId() + " " + p2.getName() + " " + p2.getStatus());

        session.close();
        sf.close();
    }
}
