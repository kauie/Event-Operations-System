package app;

import ds.MyBST;
import java.util.Comparator;
import java.util.Scanner;

public class TicketMenu {
    private final MyBST<Integer> ticketIds = new MyBST<>(Comparator.naturalOrder());

    public TicketMenu() {
        // Insert these out of order to demonstrate in-order traversal.
        ticketIds.insert(103);
        ticketIds.insert(101);
        ticketIds.insert(102);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TicketMenu menu = new TicketMenu();
        menu.showMenu(input);
        input.close();
    }

    void showMenu(Scanner input) {
        while (true) {
            System.out.println();
            System.out.println("1. List ticket IDs");
            System.out.println("2. Find a ticket ID");
            System.out.println("3. Add a ticket ID");
            System.out.println("4. Remove a ticket ID");
            System.out.println("0. Go back");
            System.out.print("Choose an option: ");

            if (input.hasNextLine() == false) {
                return;
            }

            String choice = input.nextLine().trim();

            if (choice.equals("1")) {
                // In-order traversal lists IDs from smallest to largest.
                System.out.println(ticketIds.inOrderTraversal());
            } else if (choice.equals("2") || choice.equals("3") || choice.equals("4")) {
                handleTicketChoice(input, choice);
            } else if (choice.equals("0")) {
                return;
            } else {
                System.out.println("Please enter a number from 0 to 4.");
            }
        }
    }

    private void handleTicketChoice(Scanner input, String choice) {
        int ticketId = readTicketId(input);
        if (ticketId == 0) {
            return;
        }

        // The BST reports whether each operation found or changed an ID.
        if (choice.equals("2")) {
            if (ticketIds.search(ticketId)) {
                System.out.println("Found ticket " + ticketId + ".");
            } else {
                System.out.println("Ticket not found.");
            }
        } else if (choice.equals("3")) {
            if (ticketIds.insert(ticketId)) {
                System.out.println("Added ticket ID " + ticketId + ".");
            } else {
                System.out.println("Ticket ID " + ticketId + " already exists.");
            }
        } else {
            if (ticketIds.delete(ticketId)) {
                System.out.println("Removed ticket ID " + ticketId + ".");
            } else {
                System.out.println("Ticket not found.");
            }
        }
    }

    private int readTicketId(Scanner input) {
        System.out.print("Enter a ticket ID: ");

        if (input.hasNextLine() == false) {
            return 0;
        }

        try {
            int ticketId = Integer.parseInt(input.nextLine().trim());
            if (ticketId > 0) {
                return ticketId;
            }
        } catch (NumberFormatException error) {
            // The same message below covers text and out-of-range numbers.
        }

        System.out.println("Enter a positive whole number for the ticket ID.");
        return 0;
    }
}
