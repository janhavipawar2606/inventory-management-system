package inventory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Inventory {

    // List to store all products
    ArrayList<product> productList = new ArrayList<product>();

    // =====================
    // 1. ADD PRODUCT
    // =====================
    public void addProduct(int id, String name, String category, int quantity, double price) {

        // NEW - Duplicate ID Check
        if (isDuplicateId(id)) {
            System.out.println("\n⚠️ Product with ID " + id + " already exists! Use different ID.");
            return;
        }

        // NEW - Input Validation
        if (quantity < 0) {
            System.out.println("\n⚠️ Quantity cannot be negative!");
            return;
        }
        if (price < 0) {
            System.out.println("\n⚠️ Price cannot be negative!");
            return;
        }

        product newProduct = new product(id, name, category, quantity, price);
        productList.add(newProduct);
        System.out.println("\n✅ Product Added Successfully!");
    }

    // =====================
    // NEW - DUPLICATE ID CHECK (Helper Method)
    // =====================
    private boolean isDuplicateId(int id) {
        for (product p : productList) {
            if (p.productId == id) {
                return true;      // Duplicate found
            }
        }
        return false;             // No duplicate
    }

    // =====================
    // 2. DISPLAY ALL PRODUCTS
    // =====================
    public void displayAllProducts() {
        if (productList.isEmpty()) {
            System.out.println("\n⚠️ No Products Found in Inventory!");
            return;
        }
        System.out.println("\n========= ALL PRODUCTS =========");
        for (product p : productList) {
            p.displayProduct();
        }
    }

    // =====================
    // 3. SEARCH PRODUCT
    // =====================
    public void searchProduct(int id) {
        boolean found = false;
        for (product p : productList) {
            if (p.productId == id) {
                System.out.println("\n🔍 Product Found:");
                p.displayProduct();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("\n❌ Product with ID " + id + " not found!");
        }
    }

    // =====================
    // 4. UPDATE PRODUCT
    // =====================
    public void updateProduct(int id, int newQuantity, double newPrice) {

        // NEW - Input Validation for update
        if (newQuantity < 0) {
            System.out.println("\n⚠️ Quantity cannot be negative!");
            return;
        }
        if (newPrice < 0) {
            System.out.println("\n⚠️ Price cannot be negative!");
            return;
        }

        boolean found = false;
        for (product p : productList) {
            if (p.productId == id) {
                p.quantity = newQuantity;
                p.price = newPrice;
                System.out.println("\n✅ Product Updated Successfully!");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("\n❌ Product with ID " + id + " not found!");
        }
    }

    // =====================
    // 5. DELETE PRODUCT
    // =====================
    public void deleteProduct(int id) {
        boolean found = false;
        for (product p : productList) {
            if (p.productId == id) {
                productList.remove(p);
                System.out.println("\n✅ Product Deleted Successfully!");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("\n❌ Product with ID " + id + " not found!");
        }
    }

    // =====================
    // 6. LOW STOCK ALERT
    // =====================
    public void lowStockAlert() {
        System.out.println("\n⚠️ ===== LOW STOCK PRODUCTS (Quantity < 5) =====");
        boolean found = false;
        for (product p : productList) {
            if (p.quantity < 5) {
                p.displayProduct();
                found = true;
            }
        }
        if (!found) {
            System.out.println("✅ All Products have sufficient stock!");
        }
    }

    // =====================
    // 7. NEW - TOTAL INVENTORY VALUE
    // =====================
    public void totalInventoryValue() {
        if (productList.isEmpty()) {
            System.out.println("\n⚠️ No Products Found in Inventory!");
            return;
        }

        double totalValue = 0;

        System.out.println("\n========= INVENTORY VALUE REPORT =========");
        System.out.println("-------------------------------------------");

        for (product p : productList) {
            double productValue = p.price * p.quantity;       // Value = Price x Quantity
            totalValue += productValue;
            System.out.println("Product : " + p.productName +
                             " | Qty: " + p.quantity +
                             " | Price: Rs." + p.price +
                             " | Value: Rs." + productValue);
        }

        System.out.println("-------------------------------------------");
        System.out.println("💰 Total Inventory Value = Rs." + totalValue);
        System.out.println("===========================================");
    }

    // =====================
    // 8. NEW - GENERATE BILL
    // =====================
    public void generateBill(int id, int purchaseQty, Scanner sc) {

        boolean found = false;

        for (product p : productList) {
            if (p.productId == id) {
                found = true;

                // Check if enough stock available
                if (purchaseQty > p.quantity) {
                    System.out.println("\n⚠️ Not enough stock!");
                    System.out.println("Available Quantity: " + p.quantity);
                    return;
                }

                // Calculate bill
                double totalAmount = p.price * purchaseQty;

                // Show bill
                System.out.println("\n========== BILL / RECEIPT ==========");
                System.out.println("Product Name    : " + p.productName);
                System.out.println("Category        : " + p.category);
                System.out.println("Price Each      : Rs." + p.price);
                System.out.println("Quantity Bought : " + purchaseQty);
                System.out.println("------------------------------------");
                System.out.println("💰 Total Amount : Rs." + totalAmount);
                System.out.println("====================================");
                System.out.println("  Thank you for your purchase! 🛒   ");
                System.out.println("====================================");

                // Update stock after purchase
                p.quantity = p.quantity - purchaseQty;
                System.out.println("📦 Remaining Stock: " + p.quantity);

                break;
            }
        }

        if (!found) {
            System.out.println("\n❌ Product with ID " + id + " not found!");
        }
    }

    // =====================
    // 9. NEW - DISPLAY BY CATEGORY
    // =====================
    public void displayByCategory(String category) {
        boolean found = false;

        System.out.println("\n====== PRODUCTS IN CATEGORY: " + category.toUpperCase() + " ======");

        for (product p : productList) {
            if (p.category.equalsIgnoreCase(category)) {
                p.displayProduct();
                found = true;
            }
        }

        if (!found) {
            System.out.println("⚠️ No products found in category: " + category);
        }
    }

    // =====================
    // 10. NEW - SORT PRODUCTS
    // =====================

    // Sort by Price - Low to High
    public void sortByPrice() {
        Collections.sort(productList, new Comparator<product>() {
            public int compare(product p1, product p2) {
                return Double.compare(p1.price, p2.price);
            }
        });
        System.out.println("\n✅ Products Sorted by Price (Low to High):");
        displayAllProducts();
    }

    // Sort by Name - A to Z
    public void sortByName() {
        Collections.sort(productList, new Comparator<product>() {
            public int compare(product p1, product p2) {
                return p1.productName.compareTo(p2.productName);
            }
        });
        System.out.println("\n✅ Products Sorted by Name (A to Z):");
        displayAllProducts();
    }

    // Sort by Quantity - Low to High
    public void sortByQuantity() {
        Collections.sort(productList, new Comparator<product>() {
            public int compare(product p1, product p2) {
                return Integer.compare(p1.quantity, p2.quantity);
            }
        });
        System.out.println("\n✅ Products Sorted by Quantity (Low to High):");
        displayAllProducts();
    }
}