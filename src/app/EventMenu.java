package app;

import algo.Searches;
import algo.Sorts;
import java.util.Comparator;
import java.util.Scanner;
import model.Event;

public class EventMenu {
    public static void main(String[] args) {
        Event[] events = createDemoEvents();
        Scanner input = new Scanner(System.in);
        showMenu(input, events);
        input.close();
    }

    static Event[] createDemoEvents() {
        // Start with unsorted records to demonstrate the binary search check.
        return new Event[] {
            new Event("E03", "Music Night", "2026-12-13", "Hall", 120),
            new Event("E01", "Art Fair", "2026-12-11", "Lobby", 80),
            new Event("E02", "Food Fest", "2026-12-12", "Patio", 100)
        };
    }

    public static void showMenu(Scanner input, Event[] events) {
        while (true) {
            System.out.println();
            System.out.println("1. Sort events by ID");
            System.out.println("2. Find an event (Sequential Search)");
            System.out.println("3. Find an event (Iterative Binary Search)");
            System.out.println("4. Find an event (Recursive Binary Search)");
            System.out.println("0. Go back");
            System.out.print("Choose an option: ");

            if (input.hasNextLine() == false) {
                return;
            }

            String choice = input.nextLine().trim();

            if (choice.equals("1")) {
                sortEvents(input, events);
            } else if (choice.equals("2") || choice.equals("3") || choice.equals("4")) {
                searchForEvent(input, events, choice);
            } else if (choice.equals("0")) {
                return;
            } else {
                System.out.println("Please enter a number from 0 to 4.");
            }
        }
    }

    private static void sortEvents(Scanner input, Event[] events) {
        System.out.println("1. Bubble  2. Selection  3. Insertion  4. Merge  5. Quick");
        System.out.print("Choose a sorting algorithm: ");

        if (input.hasNextLine() == false) {
            return;
        }

        String choice = input.nextLine().trim();
        EventIdComparator byId = new EventIdComparator();

        // All five algorithms sort the same event records by ID.
        if (choice.equals("1")) {
            Sorts.bubbleSort(events, byId);
        } else if (choice.equals("2")) {
            Sorts.selectionSort(events, byId);
        } else if (choice.equals("3")) {
            Sorts.insertionSort(events, byId);
        } else if (choice.equals("4")) {
            Sorts.mergeSort(events, byId);
        } else if (choice.equals("5")) {
            Sorts.quickSort(events, byId);
        } else {
            System.out.println("Please choose a sorting algorithm from 1 to 5.");
            return;
        }

        for (Event event : events) {
            System.out.println(event.getId() + " - " + event.getName());
        }
    }

    private static void searchForEvent(Scanner input, Event[] events, String choice) {
        // Each ID keeps the same index as its event in the original array.
        String[] eventIds = new String[events.length];
        for (int index = 0; index < events.length; index++) {
            eventIds[index] = events[index].getId();
        }

        // Both binary searches require sorted IDs.
        boolean useBinarySearch = choice.equals("3") || choice.equals("4");
        if (useBinarySearch == true && Searches.isSorted(eventIds) == false) {
            System.out.println("Sort the events before using binary search.");
            return;
        }

        System.out.print("Enter event ID (for example E02): ");
        if (input.hasNextLine() == false) {
            return;
        }

        String eventId = input.nextLine().trim();
        int foundIndex;

        if (choice.equals("3")) {
            foundIndex = Searches.binarySearchIterative(eventIds, eventId);
        } else if (choice.equals("4")) {
            foundIndex = Searches.binarySearchRecursive(eventIds, eventId);
        } else {
            foundIndex = Searches.sequentialSearch(eventIds, eventId);
        }

        if (foundIndex == -1) {
            System.out.println("Event not found.");
        } else {
            System.out.println("Found: " + events[foundIndex].getName());
        }
    }

    private static class EventIdComparator implements Comparator<Event> {
        @Override
        public int compare(Event first, Event second) {
            // Compare event IDs in the same order the searches use.
            return first.getId().compareTo(second.getId());
        }
    }
}