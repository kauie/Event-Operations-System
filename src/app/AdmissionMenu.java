package app;

import ds.MyMinHeap;
import ds.MyQueue;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Scanner;
import model.Attendee;
import model.AttendeeType;

class AdmissionMenu {
    private final MyQueue<Attendee> generalLine = new MyQueue<>();
    private final MyMinHeap<PriorityEntry> priorityLine =
            new MyMinHeap<>(new AdmissionPriorityComparator());
    private final HashSet<String> queuedOrAdmitted = new HashSet<>();
    private long nextArrivalOrder = 1;

    void showMenu(Scanner input, Attendee[] attendees) {
        while (true) {
            System.out.println();
            System.out.println("1. Queue an attendee by ID");
            System.out.println("2. Admit the next attendee");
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
            } else if (choice.equals("0")) {
                return;
            } else {
                System.out.println("Please enter a number from 0 to 2.");
            }
        }
    }

    private void queueAttendee(Scanner input, Attendee[] attendees) {
        System.out.print("Enter attendee ID (for example A03): ");
        if (input.hasNextLine() == false) {
            return;
        }

        String attendeeId = input.nextLine().trim();
        Attendee attendee = findAttendee(attendeeId, attendees);

        if (attendee == null) {
            System.out.println("Attendee not found.");
            return;
        }

        if (queuedOrAdmitted.contains(attendee.getId())) {
            System.out.println("That attendee has already joined a line.");
            return;
        }

        // General admission is first in, first out. Other types use the heap.
        if (attendee.getTicketType() == AttendeeType.GENERAL) {
            generalLine.enqueue(attendee);
        } else {
            priorityLine.insert(new PriorityEntry(attendee, nextArrivalOrder));
            nextArrivalOrder++;
        }

        queuedOrAdmitted.add(attendee.getId());
        System.out.println("Queued " + attendee.getName() + " (" + attendee.getTicketType() + ").");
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
