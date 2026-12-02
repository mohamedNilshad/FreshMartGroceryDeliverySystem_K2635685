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
public class K2635685_PlacedState implements K2635685_OrderState {
    @Override
    public void proceedToNextState(K2635685_DeliveryOrder order) {
        order.setState(new K2635685_ProcessingState(), "Your order is being packed at the FreshMart warehouse.");
    }

    @Override
    public void cancelOrder(K2635685_DeliveryOrder order) {
        order.setState(new K2635685_CancelledState(), "Order cancelled by customer prior to dispatch.");
    }

    @Override
    public String getStateName() { return "Placed"; }

    @Override
    public String getNextStateName() { return "Processing"; }
}