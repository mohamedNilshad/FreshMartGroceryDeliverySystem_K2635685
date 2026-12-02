/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaassignment;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import javaassignment.exception.K2635685_OrderValidationException;
import javaassignment.model.K2635685_Category;
import javaassignment.model.K2635685_Customer;
import javaassignment.model.K2635685_DeliveryOrder;
import javaassignment.model.K2635685_Product;
import javaassignment.model.K2635685_StockStatus;
import javaassignment.pattern.builder.K2635685_OrderBuilder;
import javaassignment.service.K2635685_CustomerService;
import javaassignment.service.K2635685_InventoryService;
import javaassignment.service.K2635685_InvoiceGenerator;
import javaassignment.service.K2635685_OrderService;

/**
 *
 * @author N I L S H A D
 */
public class K2635685_FreshMartGrocery {
    private static final String ADMIN_EMAIL = "admin@gmail.com";
    private static final String ADMIN_PASSWORD = "Test@123";
    private static final K2635685_InventoryService inventoryService = new K2635685_InventoryService();
    private static final K2635685_CustomerService customerService = new K2635685_CustomerService();
    private static final K2635685_OrderService orderService = new K2635685_OrderService();
    private static final Scanner scanner = new Scanner(System.in);
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        seedInitialData();

        boolean running = true;
        while (running) {
            System.out.println("\n================ FRESHMART GROCERY DELIVERY SYSTEM ================");
            System.out.println("1. Administrator Login");
            System.out.println("2. Customer Login / Register");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> handleAdminLogin();
                case "2" -> runCustomerPortal();
                case "0" -> {
                    running = false;
                    System.out.println("Exiting FreshMart System. Goodbye!");
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    // ==================== ADMINISTRATOR PORTAL ====================
    private static void handleAdminLogin() {
        System.out.println("\n--- ADMINISTRATOR LOGIN ---");
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (ADMIN_EMAIL.equalsIgnoreCase(email) && ADMIN_PASSWORD.equals(password)) {
            runAdminMenu();
        } else {
            System.out.println("[ERROR] Invalid administrator email or password.");
        }
    }

    private static void runAdminMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- ADMINISTRATOR PORTAL ---");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product Details");
            System.out.println("3. Remove Product");
            System.out.println("4. Update Stock Quantity / Status");
            System.out.println("5. View Inventory by Category");
            System.out.println("6. View All Inventory");
            System.out.println("7. Update Order Status");
            System.out.println("0. Back to Main Menu");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> handleAddProduct();
                    case "2" -> handleUpdateProduct();
                    case "3" -> handleRemoveProduct();
                    case "4" -> handleUpdateStock();
                    case "5" -> handleViewByCategory();
                    case "6" -> displayProducts(inventoryService.getAllProducts());
                    case "7" -> handleAdvanceOrderStatus();
                    case "0" -> back = true;
                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }
    
    private static void handleAddProduct() {
        System.out.print("Enter Product ID (e.g., P010): ");
        String id = scanner.nextLine().trim().toUpperCase();
        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine().trim();
        K2635685_Category category = promptCategory();
        System.out.print("Enter Unit Price (LKR): ");
        double price = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Enter Initial Stock Quantity: ");
        int qty = Integer.parseInt(scanner.nextLine().trim());

        inventoryService.addProduct(new K2635685_Product(id, name, category, price, qty));
        System.out.println("Product added successfully.");
    }

    private static void handleUpdateProduct() {
        System.out.print("Enter Product ID to update: ");
        String id = scanner.nextLine().trim().toUpperCase();
        K2635685_Product existing = inventoryService.getProductById(id);

        System.out.print("New Name (leave blank to keep '" + existing.getName() + "'): ");
        String name = scanner.nextLine().trim();
        System.out.print("Change Category? (y/n): ");
        K2635685_Category category = scanner.nextLine().trim().equalsIgnoreCase("y") ? promptCategory() : existing.getCategory();
        System.out.print("New Unit Price (enter 0 to keep " + existing.getUnitPrice() + "): ");
        double price = Double.parseDouble(scanner.nextLine().trim());

        inventoryService.updateProduct(id, name, category, price);
        System.out.println("Product updated successfully.");
    }
    
    private static void handleRemoveProduct() {
        System.out.print("Enter Product ID to remove: ");
        String id = scanner.nextLine().trim().toUpperCase();
        inventoryService.removeProduct(id);
        System.out.println("Product removed successfully.");
    }

    private static void handleUpdateStock() {
        System.out.print("Enter Product ID: ");
        String id = scanner.nextLine().trim().toUpperCase();
        System.out.println("1. Update Stock Quantity (auto-updates status)");
        System.out.println("2. Manually Override Stock Status");
        System.out.print("Select option: ");
        String opt = scanner.nextLine().trim();

        if ("1".equals(opt)) {
            System.out.print("Enter new stock quantity: ");
            int qty = Integer.parseInt(scanner.nextLine().trim());
            inventoryService.updateStockQuantity(id, qty);
        } else if ("2".equals(opt)) {
            System.out.println("1. In Stock | 2. Low Stock | 3. Out of Stock");
            String st = scanner.nextLine().trim();
            K2635685_StockStatus status = switch (st) {
                case "1" -> K2635685_StockStatus.IN_STOCK;
                case "2" -> K2635685_StockStatus.LOW_STOCK;
                case "3" -> K2635685_StockStatus.OUT_OF_STOCK;
                default -> throw new IllegalArgumentException("Invalid status choice.");
            };
            inventoryService.updateStockStatus(id, status);
        }
        System.out.println("Stock updated successfully.");
    }

    private static void handleViewByCategory() {
        K2635685_Category category = promptCategory();
        displayProducts(inventoryService.getProductsByCategory(category));
    }

    private static void handleAdvanceOrderStatus() {
        List<K2635685_DeliveryOrder> allOrders = orderService.getAllOrders();
        if (allOrders.isEmpty()) {
            System.out.println("No orders placed yet.");
            return;
        }
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("%-18s %-22s %-20s %-20s%n",
                "Order ID", "Customer", "Current Status", "Next Stage");
        System.out.println("--------------------------------------------------------------------------");
        for (K2635685_DeliveryOrder o : allOrders) {
            System.out.printf("%-18s %-22s %-20s %-20s%n",
                    o.getOrderId(), o.getCustomer().getFullName(),
                    o.getCurrentState().getStateName(), o.getCurrentState().getNextStateName());
        }
        System.out.print("Enter Order ID to advance it to the listed next stage: ");
        String orderId = scanner.nextLine().trim().toUpperCase();
        K2635685_DeliveryOrder order = orderService.getOrderById(orderId);
        System.out.println("Advancing order " + order.getOrderId() + " to "
                + order.getCurrentState().getNextStateName() + ".");
        orderService.advanceOrderStatus(orderId);
    }
    
    
    // ==================== CUSTOMER PORTAL ====================
    private static void runCustomerPortal() {
        while (true) {
            System.out.println("\n--- CUSTOMER ACCESS ---");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("0. Back to Main Menu");
            System.out.print("Select an option: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> {
                    K2635685_Customer customer = handleCustomerLogin();
                    if (customer != null) {
                        runCustomerMenu(customer);
                    }
                }
                case "2" -> {
                    try {
                        runCustomerMenu(handleRegisterCustomer());
                    } catch (Exception e) {
                        System.out.println("[ERROR] " + e.getMessage());
                    }
                }
                case "0" -> {
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static K2635685_Customer handleCustomerLogin() {
        System.out.print("NIC: ");
        String nic = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        K2635685_Customer customer = customerService.authenticateCustomer(nic, password);
        if (customer == null) {
            System.out.println("[ERROR] Invalid NIC or password. If you are new, register first.");
        }
        return customer;
    }

    private static void runCustomerMenu(K2635685_Customer customer) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- CUSTOMER DASHBOARD: " + customer.getFullName() + " ---");
            System.out.println("1. Update Customer Account");
            System.out.println("2. Browse Products by Category");
            System.out.println("3. Search Product by Name or ID");
            System.out.println("4. Place Delivery Order");
            System.out.println("5. View Order History & Invoice");
            System.out.println("6. Cancel an Order");
            System.out.println("0. Logout");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> handleUpdateCustomer(customer);
                    case "2" -> handleViewByCategory();
                    case "3" -> handleSearchProduct();
                    case "4" -> handlePlaceOrder(customer);
                    case "5" -> handleViewOrderHistory(customer);
                    case "6" -> handleCancelOrder(customer);
                    case "0" -> back = true;
                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

    private static K2635685_Customer handleRegisterCustomer() {
        System.out.print("NIC: ");
        String nic = scanner.nextLine().trim();
        System.out.print("Full Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Contact Number: ");
        String contact = scanner.nextLine().trim();
        System.out.print("Delivery Address: ");
        String address = scanner.nextLine().trim();
        System.out.print("Email Address: ");
        String email = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        K2635685_Customer customer = customerService.registerCustomer(
                nic, name, contact, address, email, password);
        System.out.println("Customer registered successfully! You are now logged in.");
        return customer;
    }

    private static void handleUpdateCustomer(K2635685_Customer c) {
        String nic = c.getNic();

        System.out.print("New Full Name (blank to keep '" + c.getFullName() + "'): ");
        String name = scanner.nextLine().trim();
        System.out.print("New Contact Number (blank to keep '" + c.getContactNumber() + "'): ");
        String contact = scanner.nextLine().trim();
        System.out.print("New Delivery Address (blank to keep '" + c.getDeliveryAddress() + "'): ");
        String address = scanner.nextLine().trim();
        System.out.print("New Email (blank to keep '" + c.getEmail() + "'): ");
        String email = scanner.nextLine().trim();

        customerService.updateCustomerProfile(nic, name, contact, address, email);
        System.out.println("Profile updated successfully.");
    }

    private static void handleSearchProduct() {
        System.out.print("Search by (1) Product ID or (2) Product Name: ");
        String opt = scanner.nextLine().trim();
        if ("1".equals(opt)) {
            System.out.print("Enter Product ID: ");
            K2635685_Product p = inventoryService.getProductById(scanner.nextLine().trim().toUpperCase());
            displayProducts(List.of(p));
        } else if ("2".equals(opt)) {
            System.out.print("Enter Product Name keyword: ");
            displayProducts(inventoryService.searchProductsByName(scanner.nextLine().trim()));
        } else {
            System.out.println("Invalid search option.");
        }
    }

    private static void handlePlaceOrder(K2635685_Customer customer) {
        K2635685_OrderBuilder builder = new K2635685_OrderBuilder().setCustomer(customer);
        Map<String, Integer> selectedQuantities = new HashMap<>();

        displayProducts(inventoryService.getAllProducts());
        while (true) {
            System.out.print("Enter Product ID to add (or 'DONE' to finish adding items): ");
            String prodId = scanner.nextLine().trim().toUpperCase();
            if ("DONE".equals(prodId)) break;

            K2635685_Product product = inventoryService.getProductById(prodId);
            int alreadySelected = selectedQuantities.getOrDefault(product.getProductId(), 0);
            int availableQuantity = product.getStockQuantity() - alreadySelected;
            if (availableQuantity <= 0) {
                System.out.println("[ERROR] No additional stock is available for " + product.getName() + ".");
                continue;
            }

            int qty;
            while (true) {
                System.out.print("Enter Quantity (available: " + availableQuantity + "): ");
                try {
                    qty = Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("[ERROR] Enter a valid whole number.");
                    continue;
                }
                if (qty <= 0 || qty > availableQuantity) {
                    System.out.println("[ERROR] Quantity must be between 1 and " + availableQuantity + ". Please enter a new quantity.");
                    continue;
                }
                break;
            }

            builder.addProduct(product, qty);
            selectedQuantities.put(product.getProductId(), alreadySelected + qty);
            System.out.println("Added: " + product.getName() + " x" + qty);
        }

        System.out.print("Enter Delivery Date (YYYY-MM-DD, must be tomorrow or later): ");
        try {
            LocalDate date = LocalDate.parse(scanner.nextLine().trim());
            builder.setDeliveryDate(date);
        } catch (DateTimeParseException e) {
            throw new K2635685_OrderValidationException("Invalid date format. Use YYYY-MM-DD.");
        }

        System.out.println("Available Time Slots:");
        System.out.println("1. 08:00 AM - 11:00 AM");
        System.out.println("2. 01:00 PM - 04:00 PM");
        System.out.println("3. 05:00 PM - 08:00 PM");
        System.out.print("Select Time Slot (1-3): ");
        String slot = switch (scanner.nextLine().trim()) {
            case "1" -> "08:00 AM - 11:00 AM";
            case "2" -> "01:00 PM - 04:00 PM";
            case "3" -> "05:00 PM - 08:00 PM";
            default -> throw new K2635685_OrderValidationException("Invalid time slot selected.");
        };
        builder.setDeliveryTimeSlot(slot);

        // Builds & validates all order rules; triggers Observer notification on placement
        K2635685_DeliveryOrder order = builder.build();
        orderService.saveOrder(order);

        // Generates detailed invoice using Decorator + Strategy chain
        K2635685_InvoiceGenerator.printInvoice(order);
    }

    private static void handleViewOrderHistory(K2635685_Customer customer) {
        List<K2635685_DeliveryOrder> history = orderService.getOrdersByCustomerNic(customer.getNic());

        if (history.isEmpty()) {
            System.out.println("No orders found for your account.");
            return;
        }

        K2635685_DeliveryOrder selectedOrder = selectCustomerOrder(history, "view");
        if (selectedOrder != null) {
            K2635685_InvoiceGenerator.printInvoice(selectedOrder);
        }
    }

    private static void handleCancelOrder(K2635685_Customer customer) {
        List<K2635685_DeliveryOrder> customerOrders = orderService.getOrdersByCustomerNic(customer.getNic());
        if (customerOrders.isEmpty()) {
            System.out.println("No orders are available to cancel.");
            return;
        }

        K2635685_DeliveryOrder selectedOrder = selectCustomerOrder(customerOrders, "cancel");
        if (selectedOrder == null) {
            return;
        }

        K2635685_InvoiceGenerator.printInvoice(selectedOrder);
        System.out.print("Cancel this order? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            orderService.cancelOrder(selectedOrder.getOrderId());
            System.out.println("Order " + selectedOrder.getOrderId() + " has been cancelled and stock restored.");
        } else {
            System.out.println("Order cancellation aborted.");
        }
    }

    private static K2635685_DeliveryOrder selectCustomerOrder(List<K2635685_DeliveryOrder> orders, String action) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-6s %-18s %-18s %-12s%n", "No.", "Order ID", "Order Status", "Order Date");
        System.out.println("--------------------------------------------------------------------------------");
        for (int i = 0; i < orders.size(); i++) {
            K2635685_DeliveryOrder order = orders.get(i);
            System.out.printf("%-6d %-18s %-18s %-12s%n",
                    i + 1, order.getOrderId(), order.getCurrentState().getStateName(), order.getOrderDate());
        }
        System.out.println("0. Back");

        while (true) {
            System.out.print("Select an order number to " + action + " (or 0 to go back): ");
            String input = scanner.nextLine().trim();
            try {
                int selection = Integer.parseInt(input);
                if (selection == 0) {
                    return null;
                }
                if (selection >= 1 && selection <= orders.size()) {
                    return orders.get(selection - 1);
                }
            } catch (NumberFormatException e) {
                // Invalid selections are handled by the shared message below.
            }
            System.out.println("[ERROR] Select a number from 0 to " + orders.size() + ".");
        }
    }

    // ==================== HELPERS & SEED DATA ====================
    private static K2635685_Category promptCategory() {
        System.out.println("Categories: 1. Vegetables | 2. Fruits | 3. Dairy | 4. Household Essentials");
        System.out.print("Select category (1-4): ");
        return switch (scanner.nextLine().trim()) {
            case "1" -> K2635685_Category.VEGETABLES;
            case "2" -> K2635685_Category.FRUITS;
            case "3" -> K2635685_Category.DAIRY;
            case "4" -> K2635685_Category.HOUSEHOLD_ESSENTIALS;
            default -> throw new IllegalArgumentException("Invalid category selection.");
        };
    }

    private static void displayProducts(List<K2635685_Product> products) {
        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }
        System.out.println("---------------------------------------------------------------------------------------");
        System.out.printf("%-8s %-25s %-22s %12s %8s %-14s%n",
                "ID", "Product Name", "Category", "Price(LKR)", "Stock", "Status");
        System.out.println("---------------------------------------------------------------------------------------");
        for (K2635685_Product p : products) {
            System.out.printf("%-8s %-25s %-22s %12.2f %8d %-14s%n",
                    p.getProductId(), p.getName(), p.getCategory().getDisplayName(),
                    p.getUnitPrice(), p.getStockQuantity(), p.getStockStatus().getLabel());
        }
        System.out.println("---------------------------------------------------------------------------------------");
    }
    
    private static void seedInitialData() {
        // Seed Products across all 4 categories and stock statuses
        inventoryService.addProduct(new K2635685_Product("P001", "Organic Carrots (1kg)", K2635685_Category.VEGETABLES, 650.00, 50));
        inventoryService.addProduct(new K2635685_Product("P002", "Red Onions (1kg)", K2635685_Category.VEGETABLES, 480.00, 40));
        
        inventoryService.addProduct(new K2635685_Product("P003", "King Coconut Pack (4)", K2635685_Category.FRUITS, 800.00, 30));
        inventoryService.addProduct(new K2635685_Product("P004", "Cavendish Bananas (1kg)", K2635685_Category.FRUITS, 420.00, 8)); // Low Stock
        
        inventoryService.addProduct(new K2635685_Product("P005", "Fresh Full Cream Milk (1L)", K2635685_Category.DAIRY, 550.00, 60));
        inventoryService.addProduct(new K2635685_Product("P006", "Cheddar Cheese Block (500g)", K2635685_Category.DAIRY, 2400.00, 25));
        
        inventoryService.addProduct(new K2635685_Product("P007", "Laundry Detergent (2kg)", K2635685_Category.HOUSEHOLD_ESSENTIALS, 1850.00, 35));
        inventoryService.addProduct(new K2635685_Product("P008", "Dishwashing Liquid (1L)", K2635685_Category.HOUSEHOLD_ESSENTIALS, 750.00, 0)); // Out of Stock

    }
    
    
}
