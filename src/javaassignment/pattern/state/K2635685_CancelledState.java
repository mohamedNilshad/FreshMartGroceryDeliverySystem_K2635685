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
public class K2635685_CancelledState implements K2635685_OrderState {
    @Override
    public void proceedToNextState(K2635685_DeliveryOrder order) {
        throw new IllegalStateException("Cannot advance a Cancelled order.");
    }

    @Override
    public void cancelOrder(K2635685_DeliveryOrder order) {
        throw new IllegalStateException("Order is already Cancelled.");
    }

    @Override
    public String getStateName() { return "Cancelled"; }

    @Override
    public String getNextStateName() { return "None"; }
}
