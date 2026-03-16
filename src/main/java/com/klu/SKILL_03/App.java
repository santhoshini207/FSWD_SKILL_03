package com.klu.SKILL_03;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        /* 3a. Products sorted by price (Ascending) */
        Query<Product> q1 = session.createQuery(
                "FROM Product ORDER BY price ASC", Product.class);

        System.out.println("Price Ascending:");
        q1.list().forEach(p ->
                System.out.println(p.getName()+" "+p.getPrice()));


        /* 3b. Products sorted by price (Descending) */
        Query<Product> q2 = session.createQuery(
                "FROM Product ORDER BY price DESC", Product.class);

        System.out.println("\nPrice Descending:");
        q2.list().forEach(p ->
                System.out.println(p.getName()+" "+p.getPrice()));


        /* 4. Sort by quantity (highest first) */
        Query<Product> q3 = session.createQuery(
                "FROM Product ORDER BY quantity DESC", Product.class);

        System.out.println("\nQuantity Highest First:");
        q3.list().forEach(p ->
                System.out.println(p.getName()+" "+p.getQuantity()));


        /* 5a. Pagination – First 3 products */
        Query<Product> q4 = session.createQuery(
                "FROM Product", Product.class);

        q4.setFirstResult(0);
        q4.setMaxResults(3);

        System.out.println("\nFirst 3 Products:");
        q4.list().forEach(p -> System.out.println(p.getName()));


        /* 5b. Pagination – Next 3 products */
        Query<Product> q5 = session.createQuery(
                "FROM Product", Product.class);

        q5.setFirstResult(3);
        q5.setMaxResults(3);

        System.out.println("\nNext 3 Products:");
        q5.list().forEach(p -> System.out.println(p.getName()));


        /* 6a. Count total products */
        Query<Long> q6 = session.createQuery(
                "SELECT count(p.id) FROM Product p", Long.class);

        System.out.println("\nTotal Products: "+q6.uniqueResult());


        /* 6b. Count products where quantity > 0 */
        Query<Long> q7 = session.createQuery(
                "SELECT count(p.id) FROM Product p WHERE quantity > 0", Long.class);

        System.out.println("Products with quantity > 0: "+q7.uniqueResult());


        /* 6c. Count grouped by description */
        Query<Object[]> q8 = session.createQuery(
                "SELECT description, count(id) FROM Product GROUP BY description",
                Object[].class);

        System.out.println("\nCount by Description:");
        for(Object[] row : q8.list()) {
            System.out.println(row[0]+" "+row[1]);
        }


        /* 6d. Minimum and Maximum price */
        Query<Object[]> q9 = session.createQuery(
                "SELECT min(price), max(price) FROM Product",
                Object[].class);

        Object[] result = q9.uniqueResult();
        System.out.println("\nMin Price: "+result[0]);
        System.out.println("Max Price: "+result[1]);


        /* 7. GROUP BY description */
        Query<Object[]> q10 = session.createQuery(
                "SELECT description, count(id) FROM Product GROUP BY description",
                Object[].class);

        System.out.println("\nGroup By Description:");
        for(Object[] row : q10.list()) {
            System.out.println(row[0]+" "+row[1]);
        }


        /* 8. Filter products within price range */
        Query<Product> q11 = session.createQuery(
                "FROM Product WHERE price BETWEEN :min AND :max",
                Product.class);

        q11.setParameter("min", 1000.0);
        q11.setParameter("max", 5000.0);

        System.out.println("\nProducts within price range:");
        q11.list().forEach(p ->
                System.out.println(p.getName() + " " + p.getPrice()));


        /* 9a. Names starting with letter */
        Query<Product> q12 = session.createQuery(
                "FROM Product WHERE name LIKE 'L%'", Product.class);

        System.out.println("\nNames starting with L:");
        q12.list().forEach(p -> System.out.println(p.getName()));


        /* 9b. Names ending with letter */
        Query<Product> q13 = session.createQuery(
                "FROM Product WHERE name LIKE '%p'", Product.class);

        System.out.println("\nNames ending with p:");
        q13.list().forEach(p -> System.out.println(p.getName()));


        /* 9c. Names containing substring */
        Query<Product> q14 = session.createQuery(
                "FROM Product WHERE name LIKE '%top%'", Product.class);

        System.out.println("\nNames containing 'top':");
        q14.list().forEach(p -> System.out.println(p.getName()));


        /* 9d. Names with exact length */
        Query<Product> q15 = session.createQuery(
                "FROM Product WHERE length(name)=6", Product.class);

        System.out.println("\nNames with 6 characters:");
        q15.list().forEach(p -> System.out.println(p.getName()));


        tx.commit();
        session.close();
        HibernateUtil.getSessionFactory().close();
    }
}