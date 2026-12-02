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
public class K2635685_ProcessingState implements K2635685_OrderState {
    @Override
    public void proceedToNextState(K2635685_DeliveryOrder order) {
        order.setState(new K2635685_OutForDeliveryState(), "Your order is now Out for Delivery with our courier.");
    }

    @Override
    public void cancelOrder(K2635685_DeliveryOrder order) {
        order.setState(new K2635685_CancelledState(), "Order cancelled during processing prior to dispatch.");
    }

    @Override
    public String getStateName() { return "Processing"; }

    @Override
    public String getNextStateName() { return "Out for Delivery"; }
}