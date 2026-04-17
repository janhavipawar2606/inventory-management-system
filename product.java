package inventory;

public class product {

    // Product details
    int productId;
    String productName;
    String category;     
    int quantity;
    double price;

    // Constructor - to create a product easily
    public product(int productId, String productName,String category, int quantity, double price) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;  
        this.quantity = quantity;
        this.price = price;
    }

    // Display single product details
    public void displayProduct() {
        System.out.println("-----------------------------");
        System.out.println("Product ID   : " + productId);
        System.out.println("Product Name : " + productName);
        System.out.println("Category     : " + category);   
        System.out.println("Quantity     : " + quantity);
        System.out.println("Price        : Rs." + price);
        System.out.println("-----------------------------");
    }
}
