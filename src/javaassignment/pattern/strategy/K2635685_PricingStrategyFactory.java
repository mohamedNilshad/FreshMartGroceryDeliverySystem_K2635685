/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaassignment.pattern.strategy;

import java.util.EnumMap;
import java.util.Map;
import javaassignment.model.K2635685_Category;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_PricingStrategyFactory {
    private static final Map<K2635685_Category, K2635685_CategoryPricingStrategy> STRATEGIES = new EnumMap<>(K2635685_Category.class);

    static {
        STRATEGIES.put(K2635685_Category.VEGETABLES, new K2635685_VegetablesPricingStrategy());
        STRATEGIES.put(K2635685_Category.FRUITS, new K2635685_FruitsPricingStrategy());
        STRATEGIES.put(K2635685_Category.DAIRY, new K2635685_DairyPricingStrategy());
        STRATEGIES.put(K2635685_Category.HOUSEHOLD_ESSENTIALS, new K2635685_HouseholdPricingStrategy());
    }

    public static K2635685_CategoryPricingStrategy getStrategy(K2635685_Category category) {
        K2635685_CategoryPricingStrategy strategy = STRATEGIES.get(category);
        if (strategy == null) {
            throw new IllegalArgumentException("No pricing strategy configured for category: " + category);
        }
        return strategy;
    }

    // Allows registering new categories dynamically at runtime without modifying billing code
    public static void registerStrategy(K2635685_Category category, K2635685_CategoryPricingStrategy strategy) {
        STRATEGIES.put(category, strategy);
    }
}