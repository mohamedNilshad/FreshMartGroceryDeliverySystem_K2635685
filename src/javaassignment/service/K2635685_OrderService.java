/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import javaassignment.exception.K2635685_OrderValidationException;
import javaassignment.model.K2635685_DeliveryOrder;
import javaassignment.model.K2635685_OrderItem;
import javaassignment.model.K2635685_Product;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_OrderService {
    private final Map<String, K2635685_DeliveryOrder> orders = new LinkedHashMap<>();

    public void saveOrder(K2635685_DeliveryOrder order) {
        if (order == null) {
            throw new K2635685_OrderValidationException("Cannot save a null order.");
        }
        orders.put(order.getOrderId(), order);
    }

    public K2635685_DeliveryOrder getOrderById(String orderId) {
        K2635685_DeliveryOrder order = orders.get(orderId);
        if (order == null) {
            throw new NoSuchElementException("Order not found with ID: " + orderId);
        }
        return order;
    }

    public List<K2635685_DeliveryOrder> getOrdersByCustomerNic(String nic) {
        return orders.values().stream()
                .filter(o -> o.getCustomer().getNic().equalsIgnoreCase(nic.trim()))
                .collect(Collectors.toList());
    }

    public List<K2635685_DeliveryOrder> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    public void advanceOrderStatus(String orderId) {
        K2635685_DeliveryOrder order = getOrderById(orderId);
        try {
            order.advanceStatus();
        } catch (IllegalStateException ex) {
            throw new K2635685_OrderValidationException(ex.getMessage(), ex);
        }
    }

    public void cancelOrder(String orderId) {
        K2635685_DeliveryOrder order = getOrderById(orderId);
        try {
            order.cancel();
            // Restore stock quantities upon valid cancellation
            for (K2635685_OrderItem item : order.getItems()) {
                K2635685_Product product = item.getProduct();
                product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
            }
        } catch (IllegalStateException ex) {
            throw new K2635685_OrderValidationException(ex.getMessage(), ex);
        }
    }
}
