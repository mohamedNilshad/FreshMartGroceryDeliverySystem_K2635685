/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.pattern.observer;

import javaassignment.model.K2635685_DeliveryOrder;

/**
 *
 * @author N I L S H A D
 */
public interface K2635685_OrderObserver {
    void update(K2635685_DeliveryOrder order, String statusName, String message);
}