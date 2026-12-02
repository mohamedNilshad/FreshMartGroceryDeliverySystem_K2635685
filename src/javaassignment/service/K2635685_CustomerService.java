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
import javaassignment.model.K2635685_Customer;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_CustomerService {
    private final Map<String, K2635685_Customer> customersByNic = new LinkedHashMap<>();

    public K2635685_Customer registerCustomer(String nic, String fullName, String contactNumber,
                                     String deliveryAddress, String email, String password) {
        if (nic == null || nic.isBlank()) {
            throw new IllegalArgumentException("NIC is required.");
        }
        String normalizedNic = nic.trim().toUpperCase();
        if (customersByNic.containsKey(normalizedNic)) {
            throw new IllegalArgumentException("A customer is already registered with NIC: " + normalizedNic);
        }
        K2635685_Customer customer = new K2635685_Customer(normalizedNic, fullName, contactNumber,
                deliveryAddress, email, password);
        customersByNic.put(normalizedNic, customer);
        return customer;
    }

    public K2635685_Customer authenticateCustomer(String nic, String password) {
        if (nic == null || password == null) {
            return null;
        }
        K2635685_Customer customer = customersByNic.get(nic.trim().toUpperCase());
        return customer != null && customer.matchesPassword(password) ? customer : null;
    }

    public K2635685_Customer getCustomerByNic(String nic) {
        if (nic == null) {
            throw new NoSuchElementException("Customer NIC cannot be null.");
        }
        K2635685_Customer customer = customersByNic.get(nic.trim().toUpperCase());
        if (customer == null) {
            throw new NoSuchElementException("No customer found with NIC: " + nic);
        }
        return customer;
    }

    public void updateCustomerProfile(String nic, String fullName, String contactNumber,
                                      String deliveryAddress, String email) {
        K2635685_Customer customer = getCustomerByNic(nic);
        if (fullName != null && !fullName.isBlank()) {
            customer.setFullName(fullName);
        }
        if (contactNumber != null && !contactNumber.isBlank()) {
            customer.setContactNumber(contactNumber);
        }
        if (deliveryAddress != null && !deliveryAddress.isBlank()) {
            customer.setDeliveryAddress(deliveryAddress);
        }
        if (email != null && !email.isBlank()) {
            customer.setEmail(email);
        }
    }

    public List<K2635685_Customer> getAllCustomers() {
        return new ArrayList<>(customersByNic.values());
    }
}