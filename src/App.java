import java.util.Scanner;

public class App {
    // Movie Data
    static String[] movies = {"1. Kalki 2898 AD (3D)", "2. Pushpa 2: The Rule", "3. Interstellar (IMAX)"};
    static double[] ticketPrices = {350.0, 300.0, 450.0};
    static int[] availableSeats = {50, 40, 30};

    // Snack Data
    static String[] snacks = {"1. Large Caramel Popcorn", "2. Nachos with Cheese", "3. Cold Drink (500ml)", "4. Combo (Popcorn + Drink)"};
    static double[] snackPrices = {250.0, 180.0, 100.0, 320.0};

    // Current Cart Totals
    static double totalTicketCost = 0;
    static double totalSnackCost = 0;
    static String bookingSummary = "";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("=================================================");
        System.out.println("   MULTIPLEX MOVIE TICKET & SNACK COUNTER POS    ");
        System.out.println("=================================================");

        do {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Book Movie Tickets");
            System.out.println("2. Order Snacks & Beverages");
            System.out.println("3. View Bill & Checkout");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            System.out.println();

            switch (choice) {
                case 1:
                    bookTickets(sc);
                    break;
                case 2:
                    orderSnacks(sc);
                    break;
                case 3:
                    generateBill();
                    break;
                case 4:
                    System.out.println("Thank you for visiting! Enjoy your show.");
                    break;
                default:
                    System.out.println("Invalid choice! Please select 1-4.");
            }
        } while (choice != 4);

        sc.close();
    }

    static void bookTickets(Scanner sc) {
        System.out.println("\n--- NOW SHOWING ---");
        for (int i = 0; i < movies.length; i++) {
            System.out.printf("%s - Rs. %.2f (Seats Left: %d)\n", movies[i], ticketPrices[i], availableSeats[i]);
        }

        System.out.print("Select movie number (1-3): ");
        int mIndex = sc.nextInt() - 1;

        if (mIndex < 0 || mIndex >= movies.length) {
            System.out.println("Invalid movie selection.");
            return;
        }

        System.out.print("Enter number of tickets: ");
        int qty = sc.nextInt();

        if (qty <= 0 || qty > availableSeats[mIndex]) {
            System.out.println("Sorry, requested seats are not available.");
            return;
        }

        availableSeats[mIndex] -= qty;
        double cost = qty * ticketPrices[mIndex];
        totalTicketCost += cost;
        bookingSummary += String.format("Tickets: %s x%d = Rs. %.2f\n", movies[mIndex].substring(3), qty, cost);

        System.out.println("Tickets booked successfully!");
    }

    static void orderSnacks(Scanner sc) {
        System.out.println("\n--- SNACK COUNTER MENU ---");
        for (int i = 0; i < snacks.length; i++) {
            System.out.printf("%s - Rs. %.2f\n", snacks[i], snackPrices[i]);
        }

        System.out.print("Select snack item (1-4): ");
        int sIndex = sc.nextInt() - 1;

        if (sIndex < 0 || sIndex >= snacks.length) {
            System.out.println("Invalid snack selection.");
            return;
        }

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        if (qty <= 0) {
            System.out.println("Quantity must be at least 1.");
            return;
        }

        double cost = qty * snackPrices[sIndex];
        totalSnackCost += cost;
        bookingSummary += String.format("Snacks:  %s x%d = Rs. %.2f\n", snacks[sIndex].substring(3), qty, cost);

        System.out.println("Snacks added to your order!");
    }

    static void generateBill() {
        double subtotal = totalTicketCost + totalSnackCost;
        if (subtotal == 0) {
            System.out.println("\nYour cart is empty! Book tickets or add snacks first.");
            return;
        }

        double gst = subtotal * 0.18;
        double grandTotal = subtotal + gst;

        System.out.println("\n=================================================");
        System.out.println("                   FINAL RECEIPT                 ");
        System.out.println("=================================================");
        System.out.print(bookingSummary);
        System.out.println("-------------------------------------------------");
        System.out.printf("Subtotal:          Rs. %.2f\n", subtotal);
        System.out.printf("GST (18%%):         Rs. %.2f\n", gst);
        System.out.printf("GRAND TOTAL:       Rs. %.2f\n", grandTotal);
        System.out.println("=================================================");

        totalTicketCost = 0;
        totalSnackCost = 0;
        bookingSummary = "";
    }
} 