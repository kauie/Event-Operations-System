
package data;

import java.util.ArrayList;

import model.Event;
import model.Attendee;
import model.AttendeeType;
import model.Ticket;
import model.Zone;
import model.Incident;
import model.AdminAction;

import ds.MyBST;
import ds.MyMinHeap;
import ds.MyQueue;
import ds.MyStack;
import ds.MyLinkedList;

public class SampleData {

    // Creates sample events
    public static ArrayList<Event> createEvents() {
        ArrayList<Event> events = new ArrayList<>();

        events.add(new Event(
            "1", "Technology Expo",
            "2027-03-15", "Cebu City", 500
        ));

        events.add(new Event(
            "2", "Science Convention",
            "2027-04-20", "Lapu-Lapu City", 300
        ));

        events.add(new Event(
            "3", "Programming Workshop",
            "2027-05-10", "Mandaue City", 150
        ));

        events.add(new Event(
            "4", "Innovation Summit",
            "2027-06-18", "Cebu City", 400
        ));

        return events;
    }

    // Creates 20 sample attendees
    public static ArrayList<Attendee> createAttendees() {
        ArrayList<Attendee> attendees = new ArrayList<>();

        attendees.add(new Attendee("1", "Alex Santos", "1", AttendeeType.VIP, "REGISTERED"));
        attendees.add(new Attendee("2", "Maria Reyes", "2", AttendeeType.PRIORITY, "REGISTERED"));
        attendees.add(new Attendee("3", "John Cruz", "3", AttendeeType.GENERAL, "REGISTERED"));
        attendees.add(new Attendee("4", "Sofia Garcia", "4", AttendeeType.GENERAL, "REGISTERED"));
        attendees.add(new Attendee("5", "Daniel Flores", "5", AttendeeType.VIP, "REGISTERED"));

        attendees.add(new Attendee("6", "Isabella Ramos", "6", AttendeeType.PRIORITY, "REGISTERED"));
        attendees.add(new Attendee("7", "Nathan Torres", "7", AttendeeType.GENERAL, "REGISTERED"));
        attendees.add(new Attendee("8", "Chloe Mendoza", "8", AttendeeType.GENERAL, "REGISTERED"));
        attendees.add(new Attendee("9", "Ethan Castillo", "9", AttendeeType.VIP, "REGISTERED"));
        attendees.add(new Attendee("10", "Amelia Rivera", "10", AttendeeType.PRIORITY, "REGISTERED"));

        attendees.add(new Attendee("11", "Lucas Fernandez", "11", AttendeeType.GENERAL, "REGISTERED"));
        attendees.add(new Attendee("12", "Mia Villanueva", "12", AttendeeType.GENERAL, "REGISTERED"));
        attendees.add(new Attendee("13", "Gabriel Bautista", "13", AttendeeType.VIP, "REGISTERED"));
        attendees.add(new Attendee("14", "Ella Navarro", "14", AttendeeType.PRIORITY, "REGISTERED"));
        attendees.add(new Attendee("15", "Caleb Morales", "15", AttendeeType.GENERAL, "REGISTERED"));

        attendees.add(new Attendee("16", "Grace Aguilar", "16", AttendeeType.GENERAL, "REGISTERED"));
        attendees.add(new Attendee("17", "Oliver Perez", "17", AttendeeType.VIP, "REGISTERED"));
        attendees.add(new Attendee("18", "Lily Gonzales", "18", AttendeeType.PRIORITY, "REGISTERED"));
        attendees.add(new Attendee("19", "Henry Diaz", "19", AttendeeType.GENERAL, "REGISTERED"));
        attendees.add(new Attendee("20", "Zoe Ramirez", "20", AttendeeType.GENERAL, "REGISTERED"));
        attendees.add(new Attendee("21", "Marian Ando", "Lapu-Lapu City", "UNREGISTERED"));

        return attendees;
    }

    // Creates 6 sample zones
    public static ArrayList<Zone> createZones() {
        ArrayList<Zone> zones = new ArrayList<>();

        zones.add(new Zone(1, "VIP Area A", 50, AttendeeType.VIP));
        zones.add(new Zone(2, "VIP Area B", 50, AttendeeType.VIP));
        zones.add(new Zone(3, "Priority Area A", 100, AttendeeType.PRIORITY));
        zones.add(new Zone(4, "Priority Area B", 100, AttendeeType.PRIORITY));
        zones.add(new Zone(5, "General Area A", 200));
        zones.add(new Zone(6, "General Area B", 200));

        return zones;
    }

    // Creates 20 sample tickets
    public static ArrayList<Ticket> createTickets() {
        ArrayList<Ticket> tickets = new ArrayList<>();

        tickets.add(new Ticket(1, 1, 1, 1, 500.00));
        tickets.add(new Ticket(2, 1, 2, 3, 350.00));
        tickets.add(new Ticket(3, 1, 3, 5, 200.00));
        tickets.add(new Ticket(4, 1, 4, 6, 200.00));
        tickets.add(new Ticket(5, 1, 5, 2, 500.00));

        tickets.add(new Ticket(6, 2, 6, 3, 350.00));
        tickets.add(new Ticket(7, 2, 7, 5, 200.00));
        tickets.add(new Ticket(8, 2, 8, 6, 200.00));
        tickets.add(new Ticket(9, 2, 9, 1, 500.00));
        tickets.add(new Ticket(10, 2, 10, 4, 350.00));

        tickets.add(new Ticket(11, 3, 11, 5, 200.00));
        tickets.add(new Ticket(12, 3, 12, 6, 200.00));
        tickets.add(new Ticket(13, 3, 13, 2, 500.00));
        tickets.add(new Ticket(14, 3, 14, 3, 350.00));
        tickets.add(new Ticket(15, 3, 15, 5, 200.00));

        tickets.add(new Ticket(16, 4, 16, 6, 200.00));
        tickets.add(new Ticket(17, 4, 17, 1, 500.00));
        tickets.add(new Ticket(18, 4, 18, 4, 350.00));
        tickets.add(new Ticket(19, 4, 19, 5, 200.00));
        tickets.add(new Ticket(20, 4, 20, 6, 200.00));

        return tickets;
    }

    // Creates 6 sample incidents
    public static ArrayList<Incident> createIncidents() {
        ArrayList<Incident> incidents = new ArrayList<>();

        incidents.add(new Incident(
            "1", "1", "Medical assistance requested",
            "HIGH", "2027-03-15 09:30"
        ));

        incidents.add(new Incident(
            "2", "2", "Lost personal belonging reported",
            "LOW", "2027-03-15 10:15"
        ));

        incidents.add(new Incident(
            "3", "3", "Overcrowding reported",
            "MEDIUM", "2027-04-20 11:00"
        ));

        incidents.add(new Incident(
            "4", "4", "Technical equipment malfunction",
            "MEDIUM", "2027-04-20 13:20"
        ));

        incidents.add(new Incident(
            "5", "5", "Attendee requested assistance",
            "LOW", "2027-05-10 14:00"
        ));

        incidents.add(new Incident(
            "6", "6", "Emergency exit access concern",
            "HIGH", "2027-06-18 15:45"
        ));

        return incidents;
    }

    // Creates a BST containing sample events
    public static MyBST<Event> createEventBST() {

        MyBST<Event> eventBST = new MyBST<>(
            (event1, event2) ->
                event1.getId().compareTo(event2.getId())
        );

        for (Event event : createEvents()) {
            eventBST.insert(event);
        }

        return eventBST;
    }

    // Creates a min-heap of attendees based on ticket priority
    public static MyMinHeap<Attendee> createAttendeeHeap() {

        MyMinHeap<Attendee> heap = new MyMinHeap<>(
            (a1, a2) -> Integer.compare(
                a1.getTicketType().getPriority(),
                a2.getTicketType().getPriority()
            )
        );

        for (Attendee attendee : createAttendees()) {
            heap.insert(attendee);
        }

        return heap;
    }

    // Creates a queue containing sample attendees
    public static MyQueue<Attendee> createAttendeeQueue() {

        MyQueue<Attendee> queue = new MyQueue<>();

        for (Attendee attendee : createAttendees()) {
            queue.enqueue(attendee);
        }

        return queue;
    }

    // Creates a stack containing sample administrative actions
    public static MyStack<AdminAction> createAdminActionStack() {

        MyStack<AdminAction> stack = new MyStack<>();

        stack.push(new AdminAction(
            "CREATE", "Event 1", null
        ));

        stack.push(new AdminAction(
            "UPDATE", "Event 2", "Old event details"
        ));

        stack.push(new AdminAction(
            "DELETE", "Event 3", "Previous event"
        ));

        return stack;
    }

    // Creates a linked list containing sample events
    public static MyLinkedList<Event> createEventList() {

        MyLinkedList<Event> eventList = new MyLinkedList<>();

        for (Event event : createEvents()) {
            eventList.add(event);
        }

        return eventList;
    }
}