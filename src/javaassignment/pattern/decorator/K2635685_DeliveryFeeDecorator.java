/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.pattern.decorator;

import javaassignment.pattern.strategy.K2635685_PricingStrategyFactory;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_DeliveryFeeDecorator extends K2635685_BillDecorator {
    private final double deliveryFee;

    public K2635685_DeliveryFeeDecorator(K2635685_BillComponent wrappedBill) {
        super(wrappedBill);
        this.deliveryFee = wrappedBill.getOrder().getItems().stream()
                .mapToDouble(item -> K2635685_PricingStrategyFactory.getStrategy(item.getProduct().getCategory()).getDeliveryFee())
                .max()
                .orElse(0.0);
    }

    @Override
    public double getDeliveryFee() {
        return deliveryFee;
    }

    @Override
    public double calculateAmount() {
        return wrappedBill.calculateAmount() + deliveryFee;
    }
}
