package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    SessionFactory sf = new Configuration().configure().buildSessionFactory();

    public void insertService()
    {
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Service s = new Service();
        s.setId(101);
        s.setName("Cloud Backup");
        s.setDate("2026-03-10");
        s.setStatus("Active");

        session.persist(s);

        tx.commit();
        session.close();

        System.out.println("Service Inserted Successfully");
    }

    public void updateService(int id,String name,String status)
    {
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        String hql = "update Service set name=:n , status=:s where id=:i";

        Query q = session.createQuery(hql);

        q.setParameter("n", name);
        q.setParameter("s", status);
        q.setParameter("i", id);

        int rows = q.executeUpdate();

        tx.commit();
        session.close();

        System.out.println(rows+" Record Updated");
    }

    public static void main(String[] args) 
    {
        ClientDemo cd = new ClientDemo();

        cd.insertService();

        cd.updateService(101,"Cloud Storage","Completed");
    }
}