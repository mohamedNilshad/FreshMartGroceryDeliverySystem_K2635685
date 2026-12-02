/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.pattern.strategy;

/**
 *
 * @author N I L S H A D
 */
public interface K2635685_CategoryPricingStrategy {
    double getDeliveryFee();
    double getMinimumOrderValue();
    double getDiscountRate(); // e.g., 0.05 for 5%
    double getTaxRate();      // e.g., 0.05 for 5%
}
