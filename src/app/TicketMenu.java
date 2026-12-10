package app;

import data.SampleData;
import ds.MyBST;
import ds.MyStack;
import java.util.Comparator;
import java.util.Scanner;
import model.AdminAction;
import model.Ticket;

public class TicketMenu {
    private static final String ADD_TICKET_ID = "Add ticket ID";
    private static final String REMOVE_TICKET_ID = "Remove ticket ID";

    private final MyBST<Integer> ticketIds = new MyBST<>(Comparator.naturalOrder());
    private final MyStack<AdminAction> undoHistory = new MyStack<>();

    public TicketMenu() {
        // Index the shared sample tickets by ID in the BST.
        for (Ticket ticket : SampleData.createTickets()) {
            ticketIds.insert(ticket.getId());
        }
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
            System.out.println("5. Undo the last ticket change");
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
            } else if (choice.equals("5")) {
                undoLastChange();
            } else if (choice.equals("0")) {
                return;
            } else {
                System.out.println("Please enter a number from 0 to 5.");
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
                // Record only changes that actually succeeded.
                undoHistory.push(new AdminAction(ADD_TICKET_ID, Integer.toString(ticketId), null));
                System.out.println("Added ticket ID " + ticketId + ".");
            } else {
                System.out.println("Ticket ID " + ticketId + " already exists.");
            }
        } else {
            if (ticketIds.delete(ticketId)) {
                undoHistory.push(new AdminAction(REMOVE_TICKET_ID, Integer.toString(ticketId), null));
                System.out.println("Removed ticket ID " + ticketId + ".");
            } else {
                System.out.println("Ticket not found.");
            }
        }
    }

    private void undoLastChange() {
        if (undoHistory.isEmpty()) {
            System.out.println("There is no ticket change to undo.");
            return;
        }

        // Read the latest action and reverse it before taking it off the stack.
        AdminAction latest = undoHistory.peek();
        int ticketId = Integer.parseInt(latest.getTarget());

        boolean reversed;
        String message;
        if (latest.getType().equals(ADD_TICKET_ID)) {
            reversed = ticketIds.delete(ticketId);
            message = "Undid addition of ticket ID " + ticketId + ".";
        } else {
            reversed = ticketIds.insert(ticketId);
            message = "Restored ticket ID " + ticketId + ".";
        }

        if (reversed == false) {
            System.out.println("Could not undo the last ticket change.");
            return;
        }

        undoHistory.pop();
        System.out.println(message);
    }

    int findExistingTicketId(String input) {
        // Registration and admission check the same BST as the ticket menu.
        int ticketId = parseTicketId(input);

        if (ticketId == 0 || ticketIds.search(ticketId) == false) {
            return 0;
        }
        return ticketId;
    }

    private int readTicketId(Scanner input) {
        System.out.print("Enter a ticket ID: ");

        if (input.hasNextLine() == false) {
            return 0;
        }

        int ticketId = parseTicketId(input.nextLine().trim());
        if (ticketId == 0) {
            System.out.println("Enter a positive whole number for the ticket ID.");
        }
        return ticketId;
    }

    private static int parseTicketId(String input) {
        try {
            int ticketId = Integer.parseInt(input);
            if (ticketId > 0) {
                return ticketId;
            }
        } catch (NumberFormatException error) {
            return 0;
        }

        return 0;
    }
}
