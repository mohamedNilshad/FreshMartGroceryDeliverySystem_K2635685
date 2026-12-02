/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.model;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_Product {
    private final String productId;
    private String name;
    private K2635685_Category category;
    private double unitPrice;
    private int stockQuantity;
    private K2635685_StockStatus stockStatus;

    public K2635685_Product(String productId, String name, K2635685_Category category, double unitPrice, int stockQuantity) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.unitPrice = unitPrice;
        setStockQuantity(stockQuantity);
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = Math.max(0, stockQuantity);
        if (this.stockQuantity == 0) {
            this.stockStatus = K2635685_StockStatus.OUT_OF_STOCK;
        } else if (this.stockQuantity <= 10) {
            this.stockStatus = K2635685_StockStatus.LOW_STOCK;
        } else {
            this.stockStatus = K2635685_StockStatus.IN_STOCK;
        }
    }

    public void setStockStatus(K2635685_StockStatus stockStatus) { this.stockStatus = stockStatus; }
    public String getProductId() { return productId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public K2635685_Category getCategory() { return category; }
    public void setCategory(K2635685_Category category) { this.category = category; }
    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
    public int getStockQuantity() { return stockQuantity; }
    public K2635685_StockStatus getStockStatus() { return stockStatus; }
}
