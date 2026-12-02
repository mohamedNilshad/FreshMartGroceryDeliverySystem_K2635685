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
public abstract class K2635685_BillDecorator implements K2635685_BillComponent {
    protected final K2635685_BillComponent wrappedBill;

    public K2635685_BillDecorator(K2635685_BillComponent wrappedBill) {
        this.wrappedBill = wrappedBill;
    }

    @Override public double getProductTotal() { return wrappedBill.getProductTotal(); }
    @Override public double getDiscountAmount() { return wrappedBill.getDiscountAmount(); }
    @Override public double getDeliveryFee() { return wrappedBill.getDeliveryFee(); }
    @Override public double getTaxAmount() { return wrappedBill.getTaxAmount(); }
    @Override public K2635685_DeliveryOrder getOrder() { return wrappedBill.getOrder(); }
}
