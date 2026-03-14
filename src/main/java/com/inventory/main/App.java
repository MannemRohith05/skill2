package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Create Product
        Product p = new Product();
        p.setId(1);
        p.setName("Laptop");
        p.setPrice(50000);
        p.setQuantity(10);

        dao.saveProduct(p);
        System.out.println("Product Saved Successfully");

        // Fetch Product
        Product product = dao.getProduct(1);
        System.out.println("Product Name: " + product.getName());

        // Update Product
        dao.updateProduct(1, 55000, 8);
        System.out.println("Product Updated Successfully");

        // Delete Product
        // dao.deleteProduct(1);
        // System.out.println("Product Deleted Successfully");
    }
}