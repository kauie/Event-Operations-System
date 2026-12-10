package app;

import ds.MyBST;
import java.util.Comparator;
import java.util.Scanner;

public class TicketMenu {
    private final MyBST<Integer> ticketIds = new MyBST<>(Comparator.naturalOrder());

    public TicketMenu() {
        // Insert these out of order to demonstrate the BST's in-order traversal.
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
            System.out.println("0. Go back");
            System.out.print("Choose an option: ");

            if (input.hasNextLine() == false) {
                return;
            }

            String choice = input.nextLine().trim();

            if (choice.equals("1")) {
                // In-order traversal lists ticket IDs from smallest to largest.
                System.out.println(ticketIds.inOrderTraversal());
            } else if (choice.equals("2")) {
                findTicket(input);
            } else if (choice.equals("0")) {
                return;
            } else {
                System.out.println("Please enter a number from 0 to 2.");
            }
        }
    }

    private void findTicket(Scanner input) {
        System.out.print("Enter a ticket ID (for example 102): ");

        if (input.hasNextLine() == false) {
            return;
        }

        int ticketId;
        try {
            ticketId = Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException error) {
            System.out.println("Enter a whole number for the ticket ID.");
            return;
        }

        // The BST follows the ID comparisons to find the ticket.
        if (ticketIds.search(ticketId)) {
            System.out.println("Found ticket " + ticketId + ".");
        } else {
            System.out.println("Ticket not found.");
        }
    }
}
