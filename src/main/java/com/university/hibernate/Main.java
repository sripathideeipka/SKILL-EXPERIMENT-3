package com.university.hibernate;

import com.university.hibernate.dao.ProductDAO;
import com.university.hibernate.model.Product;
import com.university.hibernate.util.HibernateUtil;

public class Main {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // TASK 2: Insert 8 products
        System.out.println("\n===== TASK 2: Inserting Products =====");
        dao.saveProduct(new Product("Apple iPhone 15",  "Electronics", 999.99,  25));
        dao.saveProduct(new Product("Samsung TV 55",    "Electronics", 750.00,  10));
        dao.saveProduct(new Product("Adidas Shoes",     "Footwear",    120.50,  50));
        dao.saveProduct(new Product("Nike Cap",         "Apparel",      45.00,   0));
        dao.saveProduct(new Product("Sony Headphones",  "Electronics", 299.00,  30));
        dao.saveProduct(new Product("Wooden Desk",      "Furniture",   450.00,   8));
        dao.saveProduct(new Product("HP Laptop",        "Electronics",1200.00,  15));
        dao.saveProduct(new Product("Algebra Book",     "Books",        35.99, 100));

        // TASK 3a
        System.out.println("\n===== TASK 3a: Price ASC =====");
        dao.getProductsSortedByPriceAsc().forEach(System.out::println);

        // TASK 3b
        System.out.println("\n===== TASK 3b: Price DESC =====");
        dao.getProductsSortedByPriceDesc().forEach(System.out::println);

        // TASK 4
        System.out.println("\n===== TASK 4: Quantity DESC =====");
        dao.getProductsSortedByQuantityDesc().forEach(System.out::println);

        // TASK 5
        System.out.println("\n===== TASK 5a: Page 1 (first 3) =====");
        dao.getFirstPage().forEach(System.out::println);
        System.out.println("\n===== TASK 5b: Page 2 (next 3) =====");
        dao.getSecondPage().forEach(System.out::println);

        // TASK 6
        System.out.println("\n===== TASK 6a: Total Count =====");
        System.out.println("Total: " + dao.countAllProducts());

        System.out.println("\n===== TASK 6b: In Stock (qty > 0) =====");
        System.out.println("In Stock: " + dao.countProductsInStock());

        System.out.println("\n===== TASK 6c: Count by Description =====");
        dao.countProductsByDescription().forEach(r ->
            System.out.println("Description: " + r[0] + " | Count: " + r[1]));

        System.out.println("\n===== TASK 6d: Min & Max Price =====");
        Object[] mm = dao.getMinMaxPrice();
        System.out.println("Min: " + mm[0] + " | Max: " + mm[1]);

        // TASK 7
        System.out.println("\n===== TASK 7: GROUP BY Description =====");
        dao.groupByDescription().forEach(r ->
            System.out.printf("Category: %-15s | Count: %s | Avg Price: %.2f%n", r[0], r[1], r[2]));

        // TASK 8
        System.out.println("\n===== TASK 8: Price Range $50-$500 =====");
        dao.getProductsByPriceRange(50, 500).forEach(System.out::println);

        // TASK 9
        System.out.println("\n===== TASK 9a: Starts with 'S' =====");
        dao.getProductsStartingWith("S").forEach(System.out::println);

        System.out.println("\n===== TASK 9b: Ends with 'k' =====");
        dao.getProductsEndingWith("k").forEach(System.out::println);

        System.out.println("\n===== TASK 9c: Contains 'on' =====");
        dao.getProductsContaining("on").forEach(System.out::println);

        System.out.println("\n===== TASK 9d: Exactly 8 Characters =====");
        dao.getProductsByNameLength(8).forEach(System.out::println);

        HibernateUtil.shutdown();
        System.out.println("\n===== Done =====");
    }
}
