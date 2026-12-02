/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.pattern.builder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javaassignment.model.K2635685_Customer;
import javaassignment.model.K2635685_DeliveryOrder;
import javaassignment.model.K2635685_OrderItem;
import javaassignment.model.K2635685_Product;
import javaassignment.model.K2635685_StockStatus;
import javaassignment.pattern.strategy.K2635685_PricingStrategyFactory;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_OrderBuilder {
    private String orderId = "ORD-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    private K2635685_Customer customer;
    private final List<K2635685_OrderItem> items = new ArrayList<>();
    private LocalDate deliveryDate;
    private String deliveryTimeSlot;

    public K2635685_OrderBuilder setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }

    public K2635685_OrderBuilder setCustomer(K2635685_Customer customer) {
        this.customer = customer;
        return this;
    }

    public K2635685_OrderBuilder addProduct(K2635685_Product product, int quantity) {
        if (product == null) throw new IllegalArgumentException("K2635685_Product cannot be null.");
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be at least 1.");
        this.items.add(new K2635685_OrderItem(product, quantity));
        return this;
    }

    public K2635685_OrderBuilder setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
        return this;
    }

    public K2635685_OrderBuilder setDeliveryTimeSlot(String deliveryTimeSlot) {
        this.deliveryTimeSlot = deliveryTimeSlot;
        return this;
    }

    public K2635685_DeliveryOrder build() {
        // Rule 1: K2635685_Customer must exist
        if (customer == null) {
            throw new IllegalStateException("Order must belong to a registered customer.");
        }
        // Rule 2: Orders must contain at least one product
        if (items.isEmpty()) {
            throw new IllegalStateException("Order must contain at least one product.");
        }
        // Rule 3: All selected products must be strictly IN_STOCK
        for (K2635685_OrderItem item : items) {
            if (item.getProduct().getStockStatus() != K2635685_StockStatus.IN_STOCK) {
                throw new IllegalStateException("Product '" + item.getProduct().getName() +
                        "' is not In Stock (Current status: " + item.getProduct().getStockStatus().getLabel() + ").");
            }
            if (item.getQuantity() > item.getProduct().getStockQuantity()) {
                throw new IllegalStateException("Insufficient stock for '" + item.getProduct().getName() + "'.");
            }
        }
        // Rule 4: Delivery date and time slot must be selected, and same-day delivery is not allowed
        if (deliveryDate == null) {
            throw new IllegalStateException("Delivery date must be selected.");
        }
        if (!deliveryDate.isAfter(LocalDate.now())) {
            throw new IllegalStateException("Same-day or past delivery dates are not allowed. Earliest date: " + LocalDate.now().plusDays(1));
        }
        if (deliveryTimeSlot == null || deliveryTimeSlot.isBlank()) {
            throw new IllegalStateException("Delivery time slot must be selected.");
        }
        // Rule 5: Check Minimum Order Value based on category rules
        double productTotal = items.stream().mapToDouble(K2635685_OrderItem::getSubtotal).sum();
        double requiredMinOrder = items.stream()
                .mapToDouble(i -> K2635685_PricingStrategyFactory.getStrategy(i.getProduct().getCategory()).getMinimumOrderValue())
                .max()
                .orElse(0.0);

        if (productTotal < requiredMinOrder) {
            throw new IllegalStateException(String.format(
                    "Order total (LKR %.2f) is below the required minimum order value (LKR %.2f).",
                    productTotal, requiredMinOrder));
        }

        // Deduct stock upon successful validation
        for (K2635685_OrderItem item : items) {
            K2635685_Product p = item.getProduct();
            p.setStockQuantity(p.getStockQuantity() - item.getQuantity());
        }

        return new K2635685_DeliveryOrder(orderId, customer, items, deliveryDate, deliveryTimeSlot);
    }
}