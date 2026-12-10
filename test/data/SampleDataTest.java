
package data;

import java.util.ArrayList;
import java.util.Iterator;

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

public class SampleDataTest {

    public static void main(String[] args) {

        System.out.println("===== SAMPLE DATA TEST =====");

        ArrayList<Event> events = SampleData.createEvents();
        ArrayList<Attendee> attendees = SampleData.createAttendees();
        ArrayList<Zone> zones = SampleData.createZones();
        ArrayList<Ticket> tickets = SampleData.createTickets();

        // Basic creation tests
        check("Create events", events != null);
        check("Three events created", events.size() == 3);

        check("Create attendees", attendees != null);
        check("Three attendees created", attendees.size() == 3);

        check("Create zones", zones != null);
        check("Three zones created", zones.size() == 3);

        check("Create tickets", tickets != null);
        check("Three tickets created", tickets.size() == 3);

        // Event detail tests
        check("First event ID",
                events.get(0).getId().equals("1"));

        check("First event name",
                events.get(0).getName().equals("Technology Expo"));

        // Attendee detail tests
        check("First attendee ID",
                attendees.get(0).getId().equals("1"));

        check("First attendee name",
                attendees.get(0).getName().equals("Alex Santos"));

        // Zone detail tests
        check("First zone ID",
                zones.get(0).getId() == 1);

        check("First zone name",
                zones.get(0).getName().equals("VIP Area"));

        // Ticket detail tests
        check("First ticket ID",
                tickets.get(0).getId() == 1);

        check("First ticket attendee ID",
                tickets.get(0).getAttendeeId() == 1);

        // Relationship tests
        for (Ticket ticket : tickets) {

            String eventId = String.valueOf(ticket.getEventId());
            String attendeeId = String.valueOf(ticket.getAttendeeId());

            Event event = findEvent(events, eventId);
            Attendee attendee = findAttendee(attendees, attendeeId);
            Zone zone = findZone(zones, ticket.getZoneId());

            check("Ticket " + ticket.getId()
                    + " references an existing event", event != null);

            check("Ticket " + ticket.getId()
                    + " references an existing attendee", attendee != null);

            check("Ticket " + ticket.getId()
                    + " references an existing zone", zone != null);

            check("Ticket " + ticket.getId()
                    + " matches attendee's ticket ID",
                    attendee != null &&
                    attendee.getTicketId().equals(
                        String.valueOf(ticket.getId())
                    ));
        }

        // BST tests
        MyBST<Event> eventBST = SampleData.createEventBST();

        check("Create event BST", eventBST != null);

        check("Three events inserted into BST",
                eventBST.size() == 3);

        check("Search existing event",
                eventBST.search(
                    new Event(
                        "2", "Science Convention",
                        "2027-04-20", "Lapu-Lapu City", 300
                    )
                ));

        check("Search missing event",
                !eventBST.search(
                    new Event(
                        "E999", "Unknown Event",
                        "2027-06-01", "Cebu City", 100
                    )
                ));

        check("BST events are sorted",
                eventBST.inOrderTraversal().get(0).getId().equals("1")
                && eventBST.inOrderTraversal().get(1).getId().equals("2")
                && eventBST.inOrderTraversal().get(2).getId().equals("3"));

        // Min-Heap tests
        MyMinHeap<Attendee> attendeeHeap =
                SampleData.createAttendeeHeap();

        check("Create attendee heap",
                attendeeHeap != null);

        check("Three attendees inserted into heap",
                attendeeHeap.size() == 3);

        check("VIP attendee has highest priority",
                attendeeHeap.peek().getTicketType()
                == AttendeeType.VIP);

        check("VIP attendee extracted first",
                attendeeHeap.extractMin().getTicketType()
                == AttendeeType.VIP);

        check("PRIORITY attendee extracted second",
                attendeeHeap.extractMin().getTicketType()
                == AttendeeType.PRIORITY);

        check("GENERAL attendee extracted last",
                attendeeHeap.extractMin().getTicketType()
                == AttendeeType.GENERAL);

        check("Heap is empty after extraction",
                attendeeHeap.isEmpty());

        // Queue tests
        MyQueue<Attendee> attendeeQueue =
                SampleData.createAttendeeQueue();

        check("Create attendee queue",
                attendeeQueue != null);

        check("Three attendees inserted into queue",
                attendeeQueue.size() == 3);

        check("Alex Santos is first in queue",
                attendeeQueue.peek().getName().equals("Alex Santos"));

        check("Maria Reyes is second in queue",
                getSecondAttendee(attendeeQueue).getName()
                .equals("Maria Reyes"));

        check("John Cruz is last in queue",
                getLastAttendee(attendeeQueue).getName()
                .equals("John Cruz"));

        check("Alex Santos dequeued first",
                attendeeQueue.dequeue().getName()
                .equals("Alex Santos"));

        check("Two attendees remain",
                attendeeQueue.size() == 2);

        check("Queue is not empty",
                !attendeeQueue.isEmpty());

        check("Queue is empty after remaining dequeues",
                dequeueAll(attendeeQueue) && attendeeQueue.isEmpty());

        // Stack tests
        MyStack<AdminAction> actionStack =
                SampleData.createAdminActionStack();

        check("Create administrative action stack",
                actionStack != null);

        check("Three actions inserted into stack",
                actionStack.size() == 3);

        check("DELETE action is on top",
                actionStack.peek().getType().equals("DELETE"));

        check("DELETE action is removed first",
                actionStack.pop().getType().equals("DELETE"));

        check("UPDATE action is removed second",
                actionStack.pop().getType().equals("UPDATE"));

        check("CREATE action is removed last",
                actionStack.pop().getType().equals("CREATE"));

        check("Stack is empty after popping all actions",
                actionStack.isEmpty());

        // Linked List tests
        MyLinkedList<Event> eventList =
                SampleData.createEventList();

        check("Create event linked list",
                eventList != null);

        check("Three events inserted into linked list",
                eventList.size() == 3);

        check("Linked list is not empty",
                !eventList.isEmpty());

        check("First event is Technology Expo",
                eventList.get(0).getName().equals("Technology Expo"));

        check("Second event is Science Convention",
                eventList.get(1).getName().equals("Science Convention"));

        check("Third event is Programming Workshop",
                eventList.get(2).getName().equals("Programming Workshop"));

        check("Linked list traversal contains three events",
                eventList.traverse().size() == 3);

        System.out.println("============================");
    }

    // Finds an event by ID
    private static Event findEvent(
            ArrayList<Event> events, String id) {

        for (Event event : events) {
            if (event.getId().equals(id)) {
                return event;
            }
        }

        return null;
    }

    // Finds an attendee by ID
    private static Attendee findAttendee(
            ArrayList<Attendee> attendees, String id) {

        for (Attendee attendee : attendees) {
            if (attendee.getId().equals(id)) {
                return attendee;
            }
        }

        return null;
    }

    // Finds a zone by ID
    private static Zone findZone(
            ArrayList<Zone> zones, int id) {

        for (Zone zone : zones) {
            if (zone.getId() == id) {
                return zone;
            }
        }

        return null;
    }

    // Gets the second attendee without removing items
    private static Attendee getSecondAttendee(
            MyQueue<Attendee> queue) {

        Iterator<Attendee> iterator = queue.iterator();

        iterator.next();
        return iterator.next();
    }

    // Gets the last attendee without removing items
    private static Attendee getLastAttendee(
            MyQueue<Attendee> queue) {

        Attendee last = null;

        for (Attendee attendee : queue) {
            last = attendee;
        }

        return last;
    }

    // Removes all remaining attendees
    private static boolean dequeueAll(
            MyQueue<Attendee> queue) {

        while (!queue.isEmpty()) {
            queue.dequeue();
        }

        return true;
    }

    // Displays test results
    private static void check(
            String description, boolean passed) {

        System.out.println(
            (passed ? "[PASSED] " : "[FAILED] ") + description
        );
    }
}