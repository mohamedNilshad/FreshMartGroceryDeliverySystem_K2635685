/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.model;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_OrderItem {
    private final K2635685_Product product;
    private final int quantity;

    public K2635685_OrderItem(K2635685_Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public K2635685_Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getSubtotal() { return product.getUnitPrice() * quantity; }
}
