/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.model;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javaassignment.pattern.observer.K2635685_OrderObserver;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_Customer implements K2635685_OrderObserver {
    private final String nic;
    private String fullName;
    private String contactNumber;
    private String deliveryAddress;
    private String email;
    private final String passwordSalt;
    private final String passwordHash;
    private static final int PASSWORD_HASH_ITERATIONS = 120_000;

    public K2635685_Customer(String nic, String fullName, String contactNumber, String deliveryAddress,
                    String email, String password) {
        if (nic == null || nic.isBlank() || fullName == null || fullName.isBlank() ||
            contactNumber == null || contactNumber.isBlank() || deliveryAddress == null || 
            deliveryAddress.isBlank() || email == null || email.isBlank() ||
            password == null || password.isBlank()) {
            throw new IllegalArgumentException("All customer registration fields (NIC, Name, Contact, Address, Email, Password) are mandatory.");
        }
        this.nic = nic;
        this.fullName = fullName;
        this.contactNumber = contactNumber;
        this.deliveryAddress = deliveryAddress;
        this.email = email;
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        this.passwordSalt = Base64.getEncoder().encodeToString(salt);
        this.passwordHash = hashPassword(password, salt);
    }

    public boolean matchesPassword(String password) {
        if (password == null) {
            return false;
        }
        byte[] salt = Base64.getDecoder().decode(passwordSalt);
        return MessageDigest.isEqual(
                Base64.getDecoder().decode(passwordHash),
                Base64.getDecoder().decode(hashPassword(password, salt)));
    }

    private static String hashPassword(String password, byte[] salt) {
        PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(), salt, PASSWORD_HASH_ITERATIONS, 256);
        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            return Base64.getEncoder().encodeToString(factory.generateSecret(spec).getEncoded());
        } catch (java.security.GeneralSecurityException e) {
            throw new IllegalStateException("Password hashing is not available.", e);
        } finally {
            spec.clearPassword();
        }
    }

    @Override
    public void update(K2635685_DeliveryOrder order, String statusName, String message) {
        System.out.printf("[NOTIFICATION -> %s | Email: %s | SMS: %s] Order #%s is now [%s]: %s%n",
                fullName, email, contactNumber, order.getOrderId(), statusName, message);
    }

    // Getters and setters
    public String getNic() { return nic; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}