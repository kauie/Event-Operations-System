package app;

import ds.MyLinkedList;
import ds.MyMinHeap;
import ds.MyQueue;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import model.Attendee;
import model.AttendeeType;

class AdmissionMenu {
    private final TicketMenu tickets;
    private final MyQueue<Attendee> generalLine = new MyQueue<>();
    private final MyMinHeap<PriorityEntry> priorityLine =
            new MyMinHeap<>(new AdmissionPriorityComparator());
    private final HashSet<String> queuedOrAdmitted = new HashSet<>();
    private final HashMap<String, MyLinkedList<String>> histories = new HashMap<>();
    private long nextArrivalOrder = 1;

    AdmissionMenu(TicketMenu tickets) {
        this.tickets = tickets;
    }

    void showMenu(Scanner input, Attendee[] attendees) {
        while (true) {
            System.out.println();
            System.out.println("1. Queue an attendee by ID");
            System.out.println("2. Admit the next attendee");
            System.out.println("3. View attendee activity");
            System.out.println("0. Go back");
            System.out.print("Choose an option: ");

            if (input.hasNextLine() == false) {
                return;
            }

            String choice = input.nextLine().trim();

            if (choice.equals("1")) {
                queueAttendee(input, attendees);
            } else if (choice.equals("2")) {
                admitNext();
            } else if (choice.equals("3")) {
                showHistory(input, attendees);
            } else if (choice.equals("0")) {
                return;
            } else {
                System.out.println("Please enter a number from 0 to 3.");
            }
        }
    }

    private void queueAttendee(Scanner input, Attendee[] attendees) {
        Attendee attendee = readAttendee(input, attendees);
        if (attendee == null) {
            return;
        }

        if (queuedOrAdmitted.contains(attendee.getId())) {
            System.out.println("That attendee has already joined a line.");
            return;
        }

        if (tickets.findExistingTicketId(attendee.getTicketId()) == 0) {
            System.out.println("Cannot queue " + attendee.getName()
                    + ". Ticket " + attendee.getTicketId() + " was not found.");
            return;
        }

        // General admission is first in, first out. Other types use the heap.
        String lineName;
        if (attendee.getTicketType() == AttendeeType.GENERAL) {
            generalLine.enqueue(attendee);
            lineName = "general";
        } else {
            priorityLine.insert(new PriorityEntry(attendee, nextArrivalOrder));
            nextArrivalOrder++;
            lineName = "priority";
        }

        queuedOrAdmitted.add(attendee.getId());
        recordActivity(attendee.getId(), "Joined the " + lineName + " admission line.");
        System.out.println("Queued " + attendee.getName() + " (" + attendee.getTicketType() + ").");
    }

    private Attendee readAttendee(Scanner input, Attendee[] attendees) {
        System.out.print("Enter attendee ID (for example 3): ");
        if (input.hasNextLine() == false) {
            return null;
        }

        String attendeeId = input.nextLine().trim();
        Attendee attendee = findAttendee(attendeeId, attendees);
        if (attendee == null) {
            System.out.println("Attendee not found.");
        }
        return attendee;
    }

    private void recordActivity(String attendeeId, String activity) {
        MyLinkedList<String> history = histories.get(attendeeId);

        if (history == null) {
            history = new MyLinkedList<>();
            histories.put(attendeeId, history);
        }

        // The linked list appends each activity in the order it happened.
        history.add(activity);
    }

    private void showHistory(Scanner input, Attendee[] attendees) {
        Attendee attendee = readAttendee(input, attendees);
        if (attendee == null) {
            return;
        }

        MyLinkedList<String> history = histories.get(attendee.getId());
        if (history == null) {
            System.out.println("No activity for " + attendee.getName() + ".");
            return;
        }

        System.out.println("Activity for " + attendee.getName() + ":");
        for (String activity : history) {
            System.out.println("- " + activity);
        }
    }

    private Attendee findAttendee(String attendeeId, Attendee[] attendees) {
        for (Attendee attendee : attendees) {
            if (attendee.getId().equals(attendeeId)) {
                return attendee;
            }
        }
        return null;
    }

    private void admitNext() {
        Attendee attendee;

        // Check for empty lines before calling extractMin or dequeue.
        if (priorityLine.isEmpty() == false) {
            attendee = priorityLine.extractMin().attendee;
        } else if (generalLine.isEmpty() == false) {
            attendee = generalLine.dequeue();
        } else {
            System.out.println("Nobody is waiting for admission.");
            return;
        }

        // The ticket could have been removed while the attendee was waiting.
        if (tickets.findExistingTicketId(attendee.getTicketId()) == 0) {
            queuedOrAdmitted.remove(attendee.getId());
            recordActivity(attendee.getId(), "Removed from the admission line because the ticket was missing.");
            System.out.println("Cannot admit " + attendee.getName()
                    + ". Ticket " + attendee.getTicketId() + " was removed. Queue again after it is restored.");
            return;
        }

        recordActivity(attendee.getId(), "Admitted to the venue.");
        System.out.println("Admitted " + attendee.getName() + " (" + attendee.getTicketType() + ").");
    }

    private static class PriorityEntry {
        private final Attendee attendee;
        private final long arrivalOrder;

        PriorityEntry(Attendee attendee, long arrivalOrder) {
            this.attendee = attendee;
            this.arrivalOrder = arrivalOrder;
        }
    }

    private static class AdmissionPriorityComparator implements Comparator<PriorityEntry> {
        @Override
        public int compare(PriorityEntry first, PriorityEntry second) {
            // VIP has a smaller priority number than PRIORITY in AttendeeType.
            int firstPriority = first.attendee.getTicketType().getPriority();
            int secondPriority = second.attendee.getTicketType().getPriority();

            if (firstPriority != secondPriority) {
                return Integer.compare(firstPriority, secondPriority);
            }

            // When priority ties, admit the attendee who joined first.
            return Long.compare(first.arrivalOrder, second.arrivalOrder);
        }
    }
}
