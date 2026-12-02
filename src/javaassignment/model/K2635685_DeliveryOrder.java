/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javaassignment.pattern.observer.K2635685_OrderObserver;
import javaassignment.pattern.state.K2635685_OrderState;
import javaassignment.pattern.state.K2635685_PlacedState;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_DeliveryOrder {
    private final String orderId;
    private final K2635685_Customer customer;
    private final List<K2635685_OrderItem> items;
    private final LocalDate orderDate;
    private final LocalDate deliveryDate;
    private final String deliveryTimeSlot;
    private K2635685_OrderState currentState;
    private final List<K2635685_OrderObserver> observers = new ArrayList<>();

    // Package-private constructor called by K2635685_OrderBuilder
    public K2635685_DeliveryOrder(String orderId, K2635685_Customer customer, List<K2635685_OrderItem> items,
                         LocalDate deliveryDate, String deliveryTimeSlot) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = Collections.unmodifiableList(new ArrayList<>(items));
        this.orderDate = LocalDate.now();
        this.deliveryDate = deliveryDate;
        this.deliveryTimeSlot = deliveryTimeSlot;
        this.currentState = new K2635685_PlacedState();
        
        // Automatically attach customer as an observer and notify initial placement
        addObserver(customer);
        notifyObservers("Order placed successfully for delivery on " + deliveryDate + " (" + deliveryTimeSlot + ").");
    }

    public void addObserver(K2635685_OrderObserver observer) {
        if (!observers.contains(observer)) observers.add(observer);
    }

    public void removeObserver(K2635685_OrderObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(String message) {
        for (K2635685_OrderObserver observer : observers) {
            observer.update(this, currentState.getStateName(), message);
        }
    }

    public void setState(K2635685_OrderState newState, String notificationMessage) {
        this.currentState = newState;
        notifyObservers(notificationMessage);
    }

    public void advanceStatus() {
        currentState.proceedToNextState(this);
    }

    public void cancel() {
        currentState.cancelOrder(this);
    }

    public double getProductTotal() {
        return items.stream().mapToDouble(K2635685_OrderItem::getSubtotal).sum();
    }

    // Getters
    public String getOrderId() { return orderId; }
    public K2635685_Customer getCustomer() { return customer; }
    public List<K2635685_OrderItem> getItems() { return items; }
    public LocalDate getOrderDate() { return orderDate; }
    public LocalDate getDeliveryDate() { return deliveryDate; }
    public String getDeliveryTimeSlot() { return deliveryTimeSlot; }
    public K2635685_OrderState getCurrentState() { return currentState; }
}
