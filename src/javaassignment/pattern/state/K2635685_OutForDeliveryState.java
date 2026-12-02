/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.pattern.state;

import javaassignment.model.K2635685_DeliveryOrder;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_OutForDeliveryState implements K2635685_OrderState {
    @Override
    public void proceedToNextState(K2635685_DeliveryOrder order) {
        order.setState(new K2635685_DeliveredState(), "Your order has been delivered. Thank you for shopping with FreshMart!");
    }

    @Override
    public void cancelOrder(K2635685_DeliveryOrder order) {
        throw new IllegalStateException("Cancellation denied: Order #" + order.getOrderId() + " is already Out for Delivery.");
    }

    @Override
    public String getStateName() { return "Out for Delivery"; }

    @Override
    public String getNextStateName() { return "Delivered"; }
}
