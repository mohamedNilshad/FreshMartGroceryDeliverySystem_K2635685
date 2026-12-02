/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.pattern.strategy;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_VegetablesPricingStrategy implements K2635685_CategoryPricingStrategy {
    @Override public double getDeliveryFee() { return 300.0; }
    @Override public double getMinimumOrderValue() { return 2000.0; }
    @Override public double getDiscountRate() { return 0.05; }
    @Override public double getTaxRate() { return 0.05; }
}