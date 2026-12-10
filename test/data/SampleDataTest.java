
package data;

import java.util.ArrayList;
import java.util.Iterator;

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

public class SampleDataTest {

    public static void main(String[] args) {

        System.out.println("===== SAMPLE DATA TEST =====");

        ArrayList<Event> events = SampleData.createEvents();
        ArrayList<Attendee> attendees = SampleData.createAttendees();
        ArrayList<Zone> zones = SampleData.createZones();
        ArrayList<Ticket> tickets = SampleData.createTickets();
        ArrayList<Incident> incidents = SampleData.createIncidents();

        // Basic creation tests
        check("Create events", events != null);
        check("Four events created", events.size() == 4);

        check("Create attendees", attendees != null);
        check("Twenty attendees created", attendees.size() == 20);

        check("Create zones", zones != null);
        check("Six zones created", zones.size() == 6);

        check("Create tickets", tickets != null);
        check("Twenty tickets created", tickets.size() == 20);

        check("Create incidents", incidents != null);
        check("Six incidents created", incidents.size() == 6);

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
                zones.get(0).getName().equals("VIP Area A"));

        // Ticket detail tests
        check("First ticket ID",
                tickets.get(0).getId() == 1);

        check("First ticket attendee ID",
                tickets.get(0).getAttendeeId() == 1);

        // Ticket relationship tests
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

        // Incident relationship tests
        for (Incident incident : incidents) {

            Zone zone = findZone(
                    zones,
                    Integer.parseInt(incident.getZoneId())
            );

            check("Incident " + incident.getId()
                    + " references an existing zone", zone != null);
        }

        // BST tests
        MyBST<Event> eventBST = SampleData.createEventBST();

        check("Create event BST", eventBST != null);

        check("Four events inserted into BST",
                eventBST.size() == 4);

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

        ArrayList<Event> sortedEvents =
                eventBST.inOrderTraversal();

        boolean sorted = sortedEvents.size() == 4;

        for (int i = 0; i < sortedEvents.size() - 1; i++) {
            if (sortedEvents.get(i).getId().compareTo(
                    sortedEvents.get(i + 1).getId()) >= 0) {
                sorted = false;
                break;
            }
        }

        check("BST events are sorted", sorted);

        // Min-Heap tests
        MyMinHeap<Attendee> attendeeHeap =
                SampleData.createAttendeeHeap();

        check("Create attendee heap",
                attendeeHeap != null);

        check("Twenty attendees inserted into heap",
                attendeeHeap.size() == 20);

        check("VIP attendee has highest priority",
                attendeeHeap.peek().getTicketType()
                == AttendeeType.VIP);

        int previousPriority = Integer.MIN_VALUE;
        int extractedCount = 0;
        boolean correctPriorityOrder = true;

        while (!attendeeHeap.isEmpty()) {

            Attendee attendee = attendeeHeap.extractMin();
            int currentPriority =
                    attendee.getTicketType().getPriority();

            if (currentPriority < previousPriority) {
                correctPriorityOrder = false;
            }

            previousPriority = currentPriority;
            extractedCount++;
        }

        check("Heap extracts attendees by priority",
                correctPriorityOrder);

        check("All twenty attendees extracted",
                extractedCount == 20);

        check("Heap is empty after extraction",
                attendeeHeap.isEmpty());

        // Queue tests
        MyQueue<Attendee> attendeeQueue =
                SampleData.createAttendeeQueue();

        check("Create attendee queue",
                attendeeQueue != null);

        check("Twenty attendees inserted into queue",
                attendeeQueue.size() == 20);

        check("Alex Santos is first in queue",
                attendeeQueue.peek().getName().equals("Alex Santos"));

        check("Maria Reyes is second in queue",
                getSecondAttendee(attendeeQueue).getName()
                .equals("Maria Reyes"));

        check("Last attendee matches sample data",
                getLastAttendee(attendeeQueue).getName()
                .equals(attendees.get(19).getName()));

        check("Alex Santos dequeued first",
                attendeeQueue.dequeue().getName()
                .equals("Alex Santos"));

        check("Nineteen attendees remain",
                attendeeQueue.size() == 19);

        check("Queue is not empty",
                !attendeeQueue.isEmpty());

        while (!attendeeQueue.isEmpty()) {
            attendeeQueue.dequeue();
        }

        check("Queue is empty after remaining dequeues",
                attendeeQueue.isEmpty());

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

        check("Four events inserted into linked list",
                eventList.size() == 4);

        check("Linked list is not empty",
                !eventList.isEmpty());

        check("First event is Technology Expo",
                eventList.get(0).getName().equals("Technology Expo"));

        check("Second event is Science Convention",
                eventList.get(1).getName().equals("Science Convention"));

        check("Third event is Programming Workshop",
                eventList.get(2).getName().equals("Programming Workshop"));

        check("Fourth event is Innovation Summit",
                eventList.get(3).getName().equals("Innovation Summit"));

        check("Linked list traversal contains four events",
                eventList.traverse().size() == 4);

        System.out.println("============================");
    }

    private static Event findEvent(
            ArrayList<Event> events, String id) {

        for (Event event : events) {
            if (event.getId().equals(id)) {
                return event;
            }
        }

        return null;
    }

    private static Attendee findAttendee(
            ArrayList<Attendee> attendees, String id) {

        for (Attendee attendee : attendees) {
            if (attendee.getId().equals(id)) {
                return attendee;
            }
        }

        return null;
    }

    private static Zone findZone(
            ArrayList<Zone> zones, int id) {

        for (Zone zone : zones) {
            if (zone.getId() == id) {
                return zone;
            }
        }

        return null;
    }

    private static Attendee getSecondAttendee(
            MyQueue<Attendee> queue) {

        Iterator<Attendee> iterator = queue.iterator();

        iterator.next();
        return iterator.next();
    }

    private static Attendee getLastAttendee(
            MyQueue<Attendee> queue) {

        Attendee last = null;

        for (Attendee attendee : queue) {
            last = attendee;
        }

        return last;
    }

    private static void check(
            String description, boolean passed) {

        System.out.println(
            (passed ? "[PASSED] " : "[FAILED] ") + description
        );
    }
}