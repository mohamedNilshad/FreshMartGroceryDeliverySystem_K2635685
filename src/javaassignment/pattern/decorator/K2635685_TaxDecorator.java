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
public class K2635685_TaxDecorator extends K2635685_BillDecorator {
    private final double taxAmount;

    public K2635685_TaxDecorator(K2635685_BillComponent wrappedBill) {
        super(wrappedBill);
        boolean discountEligible = wrappedBill.getProductTotal() > 10000.0;
        double computedTax = 0.0;

        for (K2635685_OrderItem item : wrappedBill.getOrder().getItems()) {
            K2635685_CategoryPricingStrategy strategy = K2635685_PricingStrategyFactory.getStrategy(item.getProduct().getCategory());
            double taxableItemValue = item.getSubtotal();
            if (discountEligible) {
                taxableItemValue -= (item.getSubtotal() * strategy.getDiscountRate());
            }
            computedTax += taxableItemValue * strategy.getTaxRate();
        }
        this.taxAmount = computedTax;
    }

    @Override
    public double getTaxAmount() {
        return taxAmount;
    }

    @Override
    public double calculateAmount() {
        return wrappedBill.calculateAmount() + taxAmount;
    }
}
