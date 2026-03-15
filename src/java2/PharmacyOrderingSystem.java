package java2;

import java.util.Scanner;

public class PharmacyOrderingSystem {

    static Scanner sc = new Scanner(System.in);

    // Inventory Arrays (Parallel Arrays)
    static String[] productCodes = {
        "P001","P002","P003","P004","P005","P006","P007","P008"
    };

    static String[] productNames = {
        "Paracetamol 500mg (10s)",
        "Ibuprofen 200mg (10s)",
        "Cetirizine 10mg (10s)",
        "Amoxicillin 500mg (10s)",
        "Vitamin C 500mg (30s)",
        "Loperamide 2mg (10s)",
        "Biogesic 500mg (10s)",
        "Neozep Cold Tablets (10s)"
    };

    static double[] prices = {
        25.50, 30.00, 18.75, 55.00, 40.00, 22.25, 27.00, 35.50
    };

    static int[] stock = {
        20, 15, 12, 8, 10, 7, 18, 9
    };

    // Cart array (same length as inventory)
    static int[] cartQty = new int[productCodes.length];

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n==== PHARMACY SYSTEM ====");
            System.out.println("1) List products");
            System.out.println("2) Search product");
            System.out.println("3) Add to cart");
            System.out.println("4) View cart");
            System.out.println("5) Checkout");
            System.out.println("6) Reports & Restock");
            System.out.println("0) Exit");

            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            switch (choice) {

                case "1":
                    listProducts();
                    break;

                case "2":
                    searchProduct();
                    break;

                case "3":
                    addToCart();
                    break;

                case "4":
                    viewCart();
                    break;

                case "5":
                    checkout();
                    break;

                case "6":
                    reportsRestock();
                    break;

                case "0":
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    // LIST PRODUCTS
    
    static void listProducts() {

        System.out.printf("\n%-5s %-6s %-30s %-10s %-6s\n",
                "Idx","Code","Name","Price","Stock");

        for (int i = 0; i < productCodes.length; i++) {

            System.out.printf("%-5d %-6s %-30s %-10.2f %-6d\n",
                    i,
                    productCodes[i],
                    productNames[i],
                    prices[i],
                    stock[i]);
        }
    }

    // SEARCH PRODUCT
    
    static void searchProduct() {

        System.out.print("Enter keyword: ");
        String keyword = sc.nextLine().toLowerCase();

        boolean found = false;

        System.out.printf("\n%-5s %-6s %-30s %-10s %-6s\n",
                "Idx","Code","Name","Price","Stock");

        for (int i = 0; i < productNames.length; i++) {

            if (productNames[i].toLowerCase().contains(keyword)) {

                System.out.printf("%-5d %-6s %-30s %-10.2f %-6d\n",
                        i,
                        productCodes[i],
                        productNames[i],
                        prices[i],
                        stock[i]);

                found = true;
            }
        }

        if (!found) {
            System.out.println("No matches.");
        }
    }

    // FIND INDEX BY CODE
   
    static int indexOfCode(String code) {

        for (int i = 0; i < productCodes.length; i++) {

            if (productCodes[i].equalsIgnoreCase(code)) {
                return i;
            }
        }

        return -1;
    }

    // ADD TO CART
    
    static void addToCart() {

    System.out.print("Enter product code: ");
    String code = sc.nextLine().trim();

    int idx = indexOfCode(code);

    if (idx == -1) {
        System.out.println("Product not found.");
        return;
    }

    while (true) {

        System.out.print("Enter quantity: ");

        try {

            int qty = Integer.parseInt(sc.nextLine().trim());

            int available = stock[idx] - cartQty[idx];

            if (qty <= 0) {
                System.out.println("Quantity must be greater than 0.");
            }
            else if (qty > available) {
                System.out.println("Not enough stock.");
            }
            else {
                cartQty[idx] += qty;
                System.out.println("Item added to cart.");
                break;
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }
}

    // VIEW CART
    
    static void viewCart() {

        double subtotal = 0;
        boolean empty = true;

        System.out.printf("\n%-6s %-30s %-10s %-6s %-10s\n",
                "Code","Name","Price","Qty","LineTotal");

        for (int i = 0; i < cartQty.length; i++) {

            if (cartQty[i] > 0) {

                double lineTotal = prices[i] * cartQty[i];

                System.out.printf("%-6s %-30s %-10.2f %-6d %-10.2f\n",
                        productCodes[i],
                        productNames[i],
                        prices[i],
                        cartQty[i],
                        lineTotal);

                subtotal += lineTotal;
                empty = false;
            }
        }

        if (empty) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.printf("\nSubtotal: %.2f\n", subtotal);
    }

    // CHECKOUT
    
    static void checkout() {

        double subtotal = 0;

        for (int i = 0; i < cartQty.length; i++) {
            subtotal += prices[i] * cartQty[i];
        }

        if (subtotal == 0) {
            System.out.println("Cart is empty.");
            return;
        }

      double discountRate = 0;

while (true) {

    System.out.println("\nAvailable Discount Codes:");
    System.out.println("SENIOR20 - 20% discount");
    System.out.println("PWD15    - 15% discount");
    System.out.println("NONE     - No discount");

    System.out.print("Enter discount code: ");
    String code = sc.nextLine().trim().toUpperCase();

    if (code.equals("SENIOR20")) {
        discountRate = 0.20;
        break;
    }
    else if (code.equals("PWD15")) {
        discountRate = 0.15;
        break;
    }
    else if (code.equals("") || code.equals("NONE")) {
        discountRate = 0;
        break;
    }
    else {
        System.out.println("Invalid discount code. Please try again.");
    }
}
        double discount = subtotal * discountRate;
        double total = subtotal - discount;

        viewCart();

        System.out.printf("\nSubtotal: %.2f\n", subtotal);
        System.out.printf("Discount: %.2f\n", discount);
        System.out.printf("Total: %.2f\n", total);

        System.out.print("Proceed with purchase? (Y/N): ");
        String confirm = sc.nextLine().trim().toUpperCase();

        if (confirm.equals("Y")) {

            for (int i = 0; i < stock.length; i++) {
                stock[i] -= cartQty[i];
                cartQty[i] = 0;
            }

            System.out.println("Purchase successful.");
        }
        else {
            System.out.println("Checkout cancelled.");
        }
    }

    // REPORTS & RESTOCK
   
    static void reportsRestock() {

        while (true) {

            System.out.println("\n--- Reports & Restock ---");
            System.out.println("1) Low stock report (<5)");
            System.out.println("2) Restock item");
            System.out.println("0) Back");

            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            switch (choice) {

                case "1":
                    lowStockReport();
                    break;

                case "2":
                    restockItem();
                    break;

                case "0":
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // LOW STOCK REPORT
   
    static void lowStockReport() {

        System.out.printf("\n%-5s %-6s %-30s %-10s %-6s\n",
                "Idx","Code","Name","Price","Stock");

        for (int i = 0; i < stock.length; i++) {

            if (stock[i] < 5) {

                System.out.printf("%-5d %-6s %-30s %-10.2f %-6d\n",
                        i,
                        productCodes[i],
                        productNames[i],
                        prices[i],
                        stock[i]);
            }
        }
    }

    // RESTOCK ITEM

    static void restockItem() {

        System.out.print("Enter product code: ");
        String code = sc.nextLine();

        int idx = indexOfCode(code);

        if (idx == -1) {
            System.out.println("Product not found.");
            return;
        }

        System.out.print("Enter quantity to add: ");
        int qty = Integer.parseInt(sc.nextLine());

        if (qty > 0) {
            stock[idx] += qty;
            System.out.println("Stock updated.");
        }
        else {
            System.out.println("Invalid quantity.");
        }
    }
}
