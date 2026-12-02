/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.pattern.decorator;

import javaassignment.model.K2635685_OrderItem;
import javaassignment.pattern.strategy.K2635685_CategoryPricingStrategy;
import javaassignment.pattern.strategy.K2635685_PricingStrategyFactory;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_DiscountDecorator extends K2635685_BillDecorator {
    private static final double DISCOUNT_THRESHOLD = 10000.0;
    private final double discountAmount;

    public K2635685_DiscountDecorator(K2635685_BillComponent wrappedBill) {
        super(wrappedBill);
        double total = wrappedBill.getProductTotal();
        if (total > DISCOUNT_THRESHOLD) {
            double computedDiscount = 0.0;
            for (K2635685_OrderItem item : wrappedBill.getOrder().getItems()) {
                K2635685_CategoryPricingStrategy strategy = K2635685_PricingStrategyFactory.getStrategy(item.getProduct().getCategory());
                computedDiscount += item.getSubtotal() * strategy.getDiscountRate();
            }
            this.discountAmount = computedDiscount;
        } else {
            this.discountAmount = 0.0;
        }
    }

    @Override
    public double getDiscountAmount() {
        return discountAmount;
    }

    @Override
    public double calculateAmount() {
        return wrappedBill.calculateAmount() - discountAmount;
    }
}