/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.service;

import javaassignment.model.K2635685_Customer;
import javaassignment.model.K2635685_DeliveryOrder;
import javaassignment.model.K2635685_OrderItem;
import javaassignment.model.K2635685_Product;
import javaassignment.pattern.decorator.K2635685_BaseProductBill;
import javaassignment.pattern.decorator.K2635685_BillComponent;
import javaassignment.pattern.decorator.K2635685_DeliveryFeeDecorator;
import javaassignment.pattern.decorator.K2635685_DiscountDecorator;
import javaassignment.pattern.decorator.K2635685_TaxDecorator;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_InvoiceGenerator {

    public static K2635685_BillComponent buildFinalBill(K2635685_DeliveryOrder order) {
        // Exact sequence required by specification:
        // 1. Product total -> 2. Discount -> 3. Delivery fee -> 4. Tax
        K2635685_BillComponent bill = new K2635685_BaseProductBill(order);
        bill = new K2635685_DiscountDecorator(bill);
        bill = new K2635685_DeliveryFeeDecorator(bill);
        bill = new K2635685_TaxDecorator(bill);
        return bill;
    }

    public static void printInvoice(K2635685_DeliveryOrder order) {
        K2635685_BillComponent finalBill = buildFinalBill(order);
        K2635685_Customer c = order.getCustomer();

        System.out.println("=========================================================================");
        System.out.println("                     FRESHMART GROCERY DELIVERY INVOICE                  ");
        System.out.println("=========================================================================");
        System.out.printf("Order ID      : %s%n", order.getOrderId());
        System.out.printf("Order Status  : %s%n", order.getCurrentState().getStateName());
        System.out.printf("Order Date    : %s%n", order.getOrderDate());
        System.out.printf("Delivery Slot : %s | %s%n", order.getDeliveryDate(), order.getDeliveryTimeSlot());
        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("Customer Name : %s (NIC: %s)%n", c.getFullName(), c.getNic());
        System.out.printf("Contact/Email : %s | %s%n", c.getContactNumber(), c.getEmail());
        System.out.printf("Address       : %s%n", c.getDeliveryAddress());
        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("%-10s %-22s %-20s %10s %5s %10s%n",
                "Prod ID", "Product Name", "Category", "Unit(LKR)", "Qty", "Subtotal");
        System.out.println("-------------------------------------------------------------------------");

        for (K2635685_OrderItem item : order.getItems()) {
            K2635685_Product p = item.getProduct();
            System.out.printf("%-10s %-22s %-20s %10.2f %5d %10.2f%n",
                    p.getProductId(), p.getName(), p.getCategory().getDisplayName(),
                    p.getUnitPrice(), item.getQuantity(), item.getSubtotal());
        }

        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("Product Total        : LKR %10.2f%n", finalBill.getProductTotal());
        System.out.printf("Discount Applied     : LKR -%9.2f%n", finalBill.getDiscountAmount());
        System.out.printf("Delivery Fee         : LKR +%9.2f%n", finalBill.getDeliveryFee());
        System.out.printf("Tax Added            : LKR +%9.2f%n", finalBill.getTaxAmount());
        System.out.println("=========================================================================");
        System.out.printf("FINAL PAYABLE AMOUNT : LKR %10.2f%n", finalBill.calculateAmount());
        System.out.println("=========================================================================");
    }
}
