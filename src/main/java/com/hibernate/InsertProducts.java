package com.hibernate;

import com.hibernate.entity.Product;
import com.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class InsertProducts {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        session.save(new Product("Laptop", "Electronics", 45000.0, 10));
        session.save(new Product("Mouse", "Electronics", 500.0, 50));
        session.save(new Product("Keyboard", "Electronics", 1500.0, 30));
        session.save(new Product("Monitor", "Electronics", 12000.0, 15));
        session.save(new Product("Headphones", "Electronics", 2000.0, 0));
        session.save(new Product("Smartphone", "Electronics", 25000.0, 20));
        session.save(new Product("Tablet", "Electronics", 18000.0, 8));
        session.save(new Product("Smartwatch", "Accessories", 8000.0, 12));

        transaction.commit();
        session.close();
        System.out.println("Products inserted successfully!");
        HibernateUtil.shutdown();
    }
}
