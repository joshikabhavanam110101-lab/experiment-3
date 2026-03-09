package com.hibernate;

import com.hibernate.entity.Product;
import com.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class HQLQueries {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        // Task 3a: Sort by price - Ascending
        System.out.println("\n=== Products sorted by price (Ascending) ===");
        Query<Product> query1 = session.createQuery("FROM Product ORDER BY price ASC", Product.class);
        query1.list().forEach(System.out::println);

        // Task 3b: Sort by price - Descending
        System.out.println("\n=== Products sorted by price (Descending) ===");
        Query<Product> query2 = session.createQuery("FROM Product ORDER BY price DESC", Product.class);
        query2.list().forEach(System.out::println);

        // Task 4: Sort by quantity (highest first)
        System.out.println("\n=== Products sorted by quantity (Highest first) ===");
        Query<Product> query3 = session.createQuery("FROM Product ORDER BY quantity DESC", Product.class);
        query3.list().forEach(System.out::println);

        // Task 5a: Pagination - First 3 products
        System.out.println("\n=== First 3 products (Pagination) ===");
        Query<Product> query4 = session.createQuery("FROM Product", Product.class);
        query4.setFirstResult(0);
        query4.setMaxResults(3);
        query4.list().forEach(System.out::println);

        // Task 5b: Pagination - Next 3 products
        System.out.println("\n=== Next 3 products (Pagination) ===");
        Query<Product> query5 = session.createQuery("FROM Product", Product.class);
        query5.setFirstResult(3);
        query5.setMaxResults(3);
        query5.list().forEach(System.out::println);

        // Task 6a: Count total products
        System.out.println("\n=== Total number of products ===");
        Query<Long> query6 = session.createQuery("SELECT COUNT(p) FROM Product p", Long.class);
        System.out.println("Total products: " + query6.uniqueResult());

        // Task 6b: Count products where quantity > 0
        System.out.println("\n=== Count products where quantity > 0 ===");
        Query<Long> query7 = session.createQuery("SELECT COUNT(p) FROM Product p WHERE p.quantity > 0", Long.class);
        System.out.println("Products with quantity > 0: " + query7.uniqueResult());

        // Task 6c: Count products grouped by description
        System.out.println("\n=== Count products grouped by description ===");
        Query<Object[]> query8 = session.createQuery("SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description", Object[].class);
        query8.list().forEach(row -> System.out.println("Description: " + row[0] + ", Count: " + row[1]));

        // Task 6d: Find minimum and maximum price
        System.out.println("\n=== Minimum and Maximum price ===");
        Query<Object[]> query9 = session.createQuery("SELECT MIN(p.price), MAX(p.price) FROM Product p", Object[].class);
        Object[] result = query9.uniqueResult();
        System.out.println("Minimum price: " + result[0] + ", Maximum price: " + result[1]);

        // Task 7: GROUP BY description
        System.out.println("\n=== Products grouped by description ===");
        Query<Object[]> query10 = session.createQuery("SELECT p.description, COUNT(p), AVG(p.price) FROM Product p GROUP BY p.description", Object[].class);
        query10.list().forEach(row -> System.out.println("Description: " + row[0] + ", Count: " + row[1] + ", Avg Price: " + row[2]));

        // Task 8: Filter products within price range
        System.out.println("\n=== Products with price between 1000 and 20000 ===");
        Query<Product> query11 = session.createQuery("FROM Product WHERE price BETWEEN 1000 AND 20000", Product.class);
        query11.list().forEach(System.out::println);

        // Task 9a: Names starting with 'M'
        System.out.println("\n=== Products starting with 'M' ===");
        Query<Product> query12 = session.createQuery("FROM Product WHERE name LIKE 'M%'", Product.class);
        query12.list().forEach(System.out::println);

        // Task 9b: Names ending with 'e'
        System.out.println("\n=== Products ending with 'e' ===");
        Query<Product> query13 = session.createQuery("FROM Product WHERE name LIKE '%e'", Product.class);
        query13.list().forEach(System.out::println);

        // Task 9c: Names containing 'art'
        System.out.println("\n=== Products containing 'art' ===");
        Query<Product> query14 = session.createQuery("FROM Product WHERE name LIKE '%art%'", Product.class);
        query14.list().forEach(System.out::println);

        // Task 9d: Names with exact character length (e.g., 5 characters)
        System.out.println("\n=== Products with name length = 5 ===");
        Query<Product> query15 = session.createQuery("FROM Product WHERE LENGTH(name) = 5", Product.class);
        query15.list().forEach(System.out::println);

        session.close();
        HibernateUtil.shutdown();
    }
}
