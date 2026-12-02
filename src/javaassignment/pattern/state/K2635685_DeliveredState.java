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
public class K2635685_DeliveredState implements K2635685_OrderState {
    @Override
    public void proceedToNextState(K2635685_DeliveryOrder order) {
        throw new IllegalStateException("Order is already Delivered.");
    }

    @Override
    public void cancelOrder(K2635685_DeliveryOrder order) {
        throw new IllegalStateException("Cancellation denied: Order has already been Delivered.");
    }

    @Override
    public String getStateName() { return "Delivered"; }

    @Override
    public String getNextStateName() { return "None"; }
}