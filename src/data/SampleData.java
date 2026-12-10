
package data;

import java.util.ArrayList;

import model.Event;
import model.Attendee;
import model.AttendeeType;
import model.Ticket;
import model.Zone;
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

        return events;
    }

    // Creates sample attendees
    public static ArrayList<Attendee> createAttendees() {
        ArrayList<Attendee> attendees = new ArrayList<>();

        attendees.add(new Attendee(
            "1", "Alex Santos", "1",
            AttendeeType.VIP, "REGISTERED"
        ));

        attendees.add(new Attendee(
            "2", "Maria Reyes", "2",
            AttendeeType.PRIORITY, "REGISTERED"
        ));

        attendees.add(new Attendee(
            "3", "John Cruz", "3",
            AttendeeType.GENERAL, "REGISTERED"
        ));

        return attendees;
    }

    // Creates sample zones
    public static ArrayList<Zone> createZones() {
        ArrayList<Zone> zones = new ArrayList<>();

        zones.add(new Zone(
            1, "VIP Area", 50, AttendeeType.VIP
        ));

        zones.add(new Zone(
            2, "Priority Area", 100, AttendeeType.PRIORITY
        ));

        zones.add(new Zone(
            3, "General Area", 350
        ));

        return zones;
    }

    // Creates sample tickets
    public static ArrayList<Ticket> createTickets() {
        ArrayList<Ticket> tickets = new ArrayList<>();

        tickets.add(new Ticket(1, 1, 1, 1, 500.00));
        tickets.add(new Ticket(2, 2, 2, 2, 300.00));
        tickets.add(new Ticket(3, 3, 3, 3, 150.00));

        return tickets;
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