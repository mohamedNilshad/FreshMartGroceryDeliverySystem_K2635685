package javaassignment.model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author N I L S H A D
 */
public enum K2635685_Category {
    VEGETABLES("Vegetables"),
    FRUITS("Fruits"),
    DAIRY("Dairy"),
    HOUSEHOLD_ESSENTIALS("Household Essentials");

    private final String displayName;
    K2635685_Category(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
