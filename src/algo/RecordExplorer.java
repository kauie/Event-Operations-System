package algo;

import model.Attendee;
import model.Event;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

// Sort and search menu for attendee and event records.
public class RecordExplorer {

    public static void run(Scanner in, List<Attendee> attendees, List<Event> events) {
        while (true) {
            System.out.println();
            System.out.println("1. Sort attendees by name");
            System.out.println("2. Sort events by capacity");
            System.out.println("3. Search attendee by ID");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            String choice = in.nextLine().trim();

            if (choice.equals("1")) {
                Attendee[] copy = attendees.toArray(new Attendee[0]); // sort a copy
                sort(askAlgorithm(in), copy, Comparator.comparing(Attendee::getName, String.CASE_INSENSITIVE_ORDER));
                print(copy);
            } else if (choice.equals("2")) {
                Event[] copy = events.toArray(new Event[0]);
                sort(askAlgorithm(in), copy, (a, b) -> Integer.compare(a.getCapacity(), b.getCapacity()));
                print(copy);
            } else if (choice.equals("3")) {
                searchAttendee(in, attendees);
            } else if (choice.equals("0")) {
                return;
            } else {
                System.out.println("Invalid choice. Please enter 0 to 3.");
            }
        }
    }

    private static void searchAttendee(Scanner in, List<Attendee> attendees) {
        if (attendees.isEmpty()) {
            System.out.println("There are no attendees.");
            return;
        }
        System.out.print("Enter attendee ID: ");
        String id = in.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("ID cannot be empty.");
            return;
        }

        Comparator<Attendee> byId = Comparator.comparing(Attendee::getId);
        Attendee[] original = attendees.toArray(new Attendee[0]);
        Attendee key = new Attendee(id, "x", "x", original[0].getTicketType(), "x"); // dummy record with the ID

        show("Sequential search", original, Searches.sequentialSearch(original, key, byId));

        Attendee[] sorted = original.clone();
        Sorts.mergeSort(sorted, byId); // binary search needs sorted data
        show("Binary search (iterative)", sorted, Searches.binarySearchIterative(sorted, key, byId));
        show("Binary search (recursive)", sorted, Searches.binarySearchRecursive(sorted, key, byId));
    }

    private static int askAlgorithm(Scanner in) {
        System.out.print("Algorithm (1 Bubble, 2 Selection, 3 Insertion, 4 Merge, 5 Quick): ");
        String text = in.nextLine().trim();
        return text.length() == 1 ? text.charAt(0) - '0' : 0;
    }

    private static <T> void sort(int algorithm, T[] data, Comparator<T> cmp) {
        if (algorithm == 1) {
            Sorts.bubbleSort(data, cmp);
        } else if (algorithm == 2) {
            Sorts.selectionSort(data, cmp);
        } else if (algorithm == 3) {
            Sorts.insertionSort(data, cmp);
        } else if (algorithm == 5) {
            Sorts.quickSort(data, cmp);
        } else {
            Sorts.mergeSort(data, cmp); // default
        }
    }

    private static <T> void print(T[] data) {
        if (data.length == 0) {
            System.out.println("There are no records.");
        }
        for (T item : data) {
            System.out.println(item);
        }
    }

    private static void show(String method, Attendee[] data, int index) {
        System.out.println(method + ": " + (index == -1 ? "not found" : data[index]));
    }
}
