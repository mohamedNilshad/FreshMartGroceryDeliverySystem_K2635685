/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import javaassignment.model.K2635685_Category;
import javaassignment.model.K2635685_Product;
import javaassignment.model.K2635685_StockStatus;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_InventoryService {
    private final Map<String, K2635685_Product> productCatalog = new LinkedHashMap<>();

    public void addProduct(K2635685_Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        if (productCatalog.containsKey(product.getProductId())) {
            throw new IllegalArgumentException("Product ID already exists: " + product.getProductId());
        }
        productCatalog.put(product.getProductId(), product);
    }

    public void updateProduct(String productId, String newName, K2635685_Category newCategory, double newUnitPrice) {
        K2635685_Product product = getProductById(productId);
        if (newName != null && !newName.isBlank()) {
            product.setName(newName);
        }
        if (newCategory != null) {
            product.setCategory(newCategory);
        }
        if (newUnitPrice > 0) {
            product.setUnitPrice(newUnitPrice);
        }
    }

    public void removeProduct(String productId) {
        if (productCatalog.remove(productId) == null) {
            throw new NoSuchElementException("Product not found with ID: " + productId);
        }
    }

    public void updateStockQuantity(String productId, int newQuantity) {
        if (newQuantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative.");
        }
        K2635685_Product product = getProductById(productId);
        product.setStockQuantity(newQuantity);
    }

    public void updateStockStatus(String productId, K2635685_StockStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Stock status cannot be null.");
        }
        K2635685_Product product = getProductById(productId);
        product.setStockStatus(newStatus);
        if (newStatus == K2635685_StockStatus.OUT_OF_STOCK) {
            product.setStockQuantity(0);
        }
    }

    public K2635685_Product getProductById(String productId) {
        K2635685_Product product = productCatalog.get(productId);
        if (product == null) {
            throw new NoSuchElementException("Product not found with ID: " + productId);
        }
        return product;
    }

    public List<K2635685_Product> getAllProducts() {
        return new ArrayList<>(productCatalog.values());
    }

    public List<K2635685_Product> getProductsByCategory(K2635685_Category category) {
        return productCatalog.values().stream()
                .filter(p -> p.getCategory() == category)
                .collect(Collectors.toList());
    }

    public List<K2635685_Product> searchProductsByName(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return Collections.emptyList();
        }
        String lowerKeyword = keyword.toLowerCase().trim();
        return productCatalog.values().stream()
                .filter(p -> p.getName().toLowerCase().contains(lowerKeyword))
                .collect(Collectors.toList());
    }
}
