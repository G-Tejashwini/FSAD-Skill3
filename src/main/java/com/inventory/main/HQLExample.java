package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

import java.util.List;

public class HQLExample {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // SELECT
        Query<Product> query = session.createQuery("from Product", Product.class);
        List<Product> list = query.getResultList();

        for (Product p : list) {
            System.out.println(p.getName() + " " + p.getPrice());
        }

        // UPDATE
        Query updateQuery = session.createQuery("update Product set price = 50000 where id = 1");
        updateQuery.executeUpdate();

        // DELETE
        Query deleteQuery = session.createQuery("delete from Product where id = 2");
        deleteQuery.executeUpdate();

        tx.commit();
        session.close();

        System.out.println("HQL operations completed");
    }
}