/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.model;

/**
 *
 * @author N I L S H A D
 */
public enum K2635685_StockStatus {
    IN_STOCK("In Stock"),
    LOW_STOCK("Low Stock"),
    OUT_OF_STOCK("Out of Stock");

    private final String label;
    K2635685_StockStatus(String label) { this.label = label; }
    public String getLabel() { return label; }
}
