package inventory;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // =============================
        // NEW - LOGIN FIRST
        // =============================
        Login login = new Login();
        boolean isLoggedIn = login.login();

        // If login failed - exit program
        if (!isLoggedIn) {
            System.out.println("\n🔒 Access Denied! Exiting System...");
            return;
        }

        // Create inventory object
        Inventory inventory = new Inventory();
        int choice;

        System.out.println("\n=========================================");
        System.out.println("  WELCOME TO INVENTORY MANAGEMENT SYSTEM ");
        System.out.println("=========================================");

        do {
            System.out.println("\n============= MAIN MENU =============");
            System.out.println("1.  Add Product");
            System.out.println("2.  Display All Products");
            System.out.println("3.  Search Product");
            System.out.println("4.  Update Product");
            System.out.println("5.  Delete Product");
            System.out.println("6.  Low Stock Alert");
            System.out.println("7.  Total Inventory Value");   // NEW
            System.out.println("8.  Generate Bill");           // NEW
            System.out.println("9.  Display By Category");     // NEW
            System.out.println("10. Sort Products");           // NEW
            System.out.println("11. Exit");
            System.out.println("=====================================");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    // Add Product - Updated with category
                    System.out.println("\n--- ADD NEW PRODUCT ---");
                    System.out.print("Enter Product ID       : ");
                    int id = sc.nextInt();
                    System.out.print("Enter Product Name     : ");
                    String name = sc.next();
                    System.out.print("Enter Category         : ");
                    String category = sc.next();
                    System.out.print("Enter Quantity         : ");
                    int qty = sc.nextInt();
                    System.out.print("Enter Price            : ");
                    double price = sc.nextDouble();
                    inventory.addProduct(id, name, category, qty, price);
                    break;

                case 2:
                    // Display All Products
                    inventory.displayAllProducts();
                    break;

                case 3:
                    // Search Product
                    System.out.print("\nEnter Product ID to Search: ");
                    int searchId = sc.nextInt();
                    inventory.searchProduct(searchId);
                    break;

                case 4:
                    // Update Product
                    System.out.println("\n--- UPDATE PRODUCT ---");
                    System.out.print("Enter Product ID to Update : ");
                    int updateId = sc.nextInt();
                    System.out.print("Enter New Quantity         : ");
                    int newQty = sc.nextInt();
                    System.out.print("Enter New Price            : ");
                    double newPrice = sc.nextDouble();
                    inventory.updateProduct(updateId, newQty, newPrice);
                    break;

                case 5:
                    // Delete Product
                    System.out.print("\nEnter Product ID to Delete: ");
                    int deleteId = sc.nextInt();
                    inventory.deleteProduct(deleteId);
                    break;

                case 6:
                    // Low Stock Alert
                    inventory.lowStockAlert();
                    break;

                case 7:
                    // NEW - Total Inventory Value
                    inventory.totalInventoryValue();
                    break;

                case 8:
                    // NEW - Generate Bill
                    System.out.println("\n--- GENERATE BILL ---");
                    System.out.print("Enter Product ID        : ");
                    int billId = sc.nextInt();
                    System.out.print("Enter Quantity to Buy   : ");
                    int billQty = sc.nextInt();
                    inventory.generateBill(billId, billQty, sc);
                    break;

                case 9:
                    // NEW - Display By Category
                    System.out.print("\nEnter Category Name: ");
                    String searchCategory = sc.next();
                    inventory.displayByCategory(searchCategory);
                    break;

                case 10:
                    // NEW - Sort Products
                    System.out.println("\n--- SORT PRODUCTS ---");
                    System.out.println("1. Sort by Price (Low to High)");
                    System.out.println("2. Sort by Name (A to Z)");
                    System.out.println("3. Sort by Quantity (Low to High)");
                    System.out.print("Enter Sort Choice: ");
                    int sortChoice = sc.nextInt();

                    switch (sortChoice) {
                        case 1:
                            inventory.sortByPrice();
                            break;
                        case 2:
                            inventory.sortByName();
                            break;
                        case 3:
                            inventory.sortByQuantity();
                            break;
                        default:
                            System.out.println("⚠️ Invalid Sort Choice!");
                    }
                    break;

                case 11:
                    // Exit
                    System.out.println("\n👋 Thank you for using Inventory Management System!");
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("\n⚠️ Invalid Choice! Please enter between 1-11");
            }

        } while (choice != 11);

        sc.close();
    }
}