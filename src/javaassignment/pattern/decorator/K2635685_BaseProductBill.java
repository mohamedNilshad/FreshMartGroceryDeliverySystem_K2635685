/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.pattern.decorator;

import javaassignment.model.K2635685_DeliveryOrder;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_BaseProductBill implements K2635685_BillComponent {
    private final K2635685_DeliveryOrder order;

    public K2635685_BaseProductBill(K2635685_DeliveryOrder order) {
        this.order = order;
    }

    @Override public double calculateAmount() { return order.getProductTotal(); }
    @Override public double getProductTotal() { return order.getProductTotal(); }
    @Override public double getDiscountAmount() { return 0.0; }
    @Override public double getDeliveryFee() { return 0.0; }
    @Override public double getTaxAmount() { return 0.0; }
    @Override public K2635685_DeliveryOrder getOrder() { return order; }
}
