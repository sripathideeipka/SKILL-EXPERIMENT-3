package com.university.hibernate.dao;

import com.university.hibernate.model.Product;
import com.university.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ProductDAO {

    // INSERT
    public void saveProduct(Product product) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(product);
            tx.commit();
            System.out.println("Saved: " + product.getName());
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // TASK 3a: Sort by price ASC
    public List<Product> getProductsSortedByPriceAsc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Product p ORDER BY p.price ASC", Product.class).list();
        }
    }

    // TASK 3b: Sort by price DESC
    public List<Product> getProductsSortedByPriceDesc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Product p ORDER BY p.price DESC", Product.class).list();
        }
    }

    // TASK 4: Sort by quantity DESC
    public List<Product> getProductsSortedByQuantityDesc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Product p ORDER BY p.quantity DESC", Product.class).list();
        }
    }

    // TASK 5a: First 3 products (Page 1)
    public List<Product> getFirstPage() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> q = session.createQuery("FROM Product p ORDER BY p.id", Product.class);
            q.setFirstResult(0);
            q.setMaxResults(3);
            return q.list();
        }
    }

    // TASK 5b: Next 3 products (Page 2)
    public List<Product> getSecondPage() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> q = session.createQuery("FROM Product p ORDER BY p.id", Product.class);
            q.setFirstResult(3);
            q.setMaxResults(3);
            return q.list();
        }
    }

    // TASK 6a: Count all
    public long countAllProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT COUNT(p) FROM Product p", Long.class).uniqueResult();
        }
    }

    // TASK 6b: Count in stock
    public long countProductsInStock() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0", Long.class).uniqueResult();
        }
    }

    // TASK 6c: Count grouped by description
    public List<Object[]> countProductsByDescription() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description",
                Object[].class).list();
        }
    }

    // TASK 6d: Min and Max price
    public Object[] getMinMaxPrice() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "SELECT MIN(p.price), MAX(p.price) FROM Product p", Object[].class).uniqueResult();
        }
    }

    // TASK 7: GROUP BY description with AVG
    public List<Object[]> groupByDescription() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "SELECT p.description, COUNT(p), AVG(p.price) FROM Product p GROUP BY p.description",
                Object[].class).list();
        }
    }

    // TASK 8: WHERE – price range
    public List<Product> getProductsByPriceRange(double minPrice, double maxPrice) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> q = session.createQuery(
                "FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice ORDER BY p.price",
                Product.class);
            q.setParameter("minPrice", minPrice);
            q.setParameter("maxPrice", maxPrice);
            return q.list();
        }
    }

    // TASK 9a: Names starting with prefix
    public List<Product> getProductsStartingWith(String prefix) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> q = session.createQuery(
                "FROM Product p WHERE p.name LIKE :pattern", Product.class);
            q.setParameter("pattern", prefix + "%");
            return q.list();
        }
    }

    // TASK 9b: Names ending with suffix
    public List<Product> getProductsEndingWith(String suffix) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> q = session.createQuery(
                "FROM Product p WHERE p.name LIKE :pattern", Product.class);
            q.setParameter("pattern", "%" + suffix);
            return q.list();
        }
    }

    // TASK 9c: Names containing substring
    public List<Product> getProductsContaining(String substring) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> q = session.createQuery(
                "FROM Product p WHERE p.name LIKE :pattern", Product.class);
            q.setParameter("pattern", "%" + substring + "%");
            return q.list();
        }
    }

    // TASK 9d: Names with exact character length
    public List<Product> getProductsByNameLength(int length) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> q = session.createQuery(
                "FROM Product p WHERE p.name LIKE :pattern", Product.class);
            q.setParameter("pattern", "_".repeat(length));
            return q.list();
        }
    }
}
