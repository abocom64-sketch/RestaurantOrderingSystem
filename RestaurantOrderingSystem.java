import java.util.Scanner;

public class RestaurantOrderingSystem {

    // CLASS LEVEL ARRAYS
    // Malaysian food menu + prices
    // Arrays are placed OUTSIDE the main so all functions can access the menu and prices.
    // This supports modular programming and avoids repeating data inside each function.
    static String[] items = {"Nasi Lemak", "Mee Goreng", "Chicken Rice", "Teh Tarik"};
    static double[] prices = {8.00, 7.00, 9.00, 3.00};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double total = 0; // Stores the total price of all ordered items
        boolean ordering = true; // Controls the loop for multiple orders

        System.out.println("*** Welcome to Warung Selera Malaysia ***");

        //  ORDERING LOOP
        while (ordering) {

            displayMenu();  // // Show Malaysian food men

            System.out.print("Enter your choice (1-4) or 5 to exit: ");
            int choice = getValidChoice(sc); // Ensures the user enters a valid menu number


            if (choice == 5) {
                break; // Exit ordering and move to receipt
            }

            System.out.print("Enter quantity: ");
            int quantity = getValidQuantity(sc); // Ensures quantity is positive

            double subtotal = calculateSubtotal(choice, quantity);
            total += subtotal; // Add subtotal to total order price


            System.out.printf("Added to order: %s x%d  → RM %.2f\n",
                    items[choice - 1], quantity, subtotal);
            // Ask the user if they want to continue ordering
               System.out.print("Do you want to order another item? (yes/no): ");
            sc.nextLine(); // clear buffer
            String again = sc.nextLine();

            if (again.equalsIgnoreCase("no")) {
                ordering = false; // Stop ordering loop
            }
        }

        // After the loop ends → print final bill
        printReceipt(total);

        System.out.println("\nTerima kasih! Please come again.");
        sc.close();
    }
    // FUNCTION: DISPLAY MENU
    // Prints all food items and their corresponding prices
    public static void displayMenu() {
        System.out.println("\n---------- MALAYSIAN MENU ----------");
        for (int i = 0; i < items.length; i++) {
            System.out.printf("%d. %-15s RM %.2f\n", (i + 1), items[i], prices[i]);
        }
        System.out.println("5. Exit & Print Bill");
        System.out.println("-------------------------------------");
    }

    // VALIDATE USER CHOICE
    // Ensures user input is between 1 and 5
    public static int getValidChoice(Scanner sc) {
        int choice;
        while (true) {
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                if (choice >= 1 && choice <= 5) {
                    return choice;
                }
            }
            System.out.print("Invalid input. Enter a number between 1 and 5: ");
            sc.nextLine(); // Remove invalid input
        }
    }

    //VALIDATE QUANTITY
    // Ensures users enter a positive number for quantity
    public static int getValidQuantity(Scanner sc) {
        int qty;
        while (true) {
            if (sc.hasNextInt()) {
                qty = sc.nextInt();
                if (qty > 0) {
                    return qty;
                }
            }
            System.out.print("Invalid quantity. Enter a positive number: ");
            sc.nextLine();
        }
    }

    //  CALCULATE SUBTOTAL
    // Subtotal = price of selected item × quantity
    public static double calculateSubtotal(int itemIndex, int quantity) {
        return prices[itemIndex - 1] * quantity;
    }

    // PRINT RECEIPT
    // Includes subtotal, Malaysian SST (6%), and final total

    public static void printReceipt(double total) {
        double tax = total * 0.06;       // Malaysian Service Tax  = 6%
        double finalTotal = total + tax;

        System.out.println("\n========== FINAL RECEIPT ==========");
        System.out.printf("Subtotal: RM %.2f\n", total);
        System.out.printf("SST 6%%: RM %.2f\n", tax);
        System.out.printf("Total Amount: RM %.2f\n", finalTotal);
        System.out.println("===================================");
    }
}
