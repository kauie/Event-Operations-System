package app;

import algo.Searches;
import algo.Sorts;
import java.util.Comparator;
import java.util.Scanner;
import java.util.function.Function;

class RecordMenu<T> {
    private final String recordType;
    private final String exampleId;
    private final Function<T, String> getId;
    private final Function<T, String> getName;

    RecordMenu(String recordType, String exampleId,
            Function<T, String> getId, Function<T, String> getName) {
        this.recordType = recordType;
        this.exampleId = exampleId;
        this.getId = getId;
        this.getName = getName;
    }

    void showMenu(Scanner input, T[] records) {
        while (true) {
            System.out.println();
            System.out.println("1. Sort " + recordType + "s by ID");
            System.out.println("2. Find an " + recordType + " (Sequential Search)");
            System.out.println("3. Find an " + recordType + " (Iterative Binary Search)");
            System.out.println("4. Find an " + recordType + " (Recursive Binary Search)");
            System.out.println("0. Go back");
            System.out.print("Choose an option: ");

            if (input.hasNextLine() == false) {
                return;
            }

            String choice = input.nextLine().trim();

            if (choice.equals("1")) {
                sortRecords(input, records);
            } else if (choice.equals("2") || choice.equals("3") || choice.equals("4")) {
                searchForRecord(input, records, choice);
            } else if (choice.equals("0")) {
                return;
            } else {
                System.out.println("Please enter a number from 0 to 4.");
            }
        }
    }

    private void sortRecords(Scanner input, T[] records) {
        System.out.println("1. Bubble  2. Selection  3. Insertion  4. Merge  5. Quick");
        System.out.print("Choose a sorting algorithm: ");

        if (input.hasNextLine() == false) {
            return;
        }

        String choice = input.nextLine().trim();

        // Compare IDs using the same text order as the search methods.
        Comparator<T> byId = Comparator.comparing(getId);

        if (choice.equals("1")) {
            Sorts.bubbleSort(records, byId);
        } else if (choice.equals("2")) {
            Sorts.selectionSort(records, byId);
        } else if (choice.equals("3")) {
            Sorts.insertionSort(records, byId);
        } else if (choice.equals("4")) {
            Sorts.mergeSort(records, byId);
        } else if (choice.equals("5")) {
            Sorts.quickSort(records, byId);
        } else {
            System.out.println("Please choose a sorting algorithm from 1 to 5.");
            return;
        }

        for (T record : records) {
            System.out.println(getId.apply(record) + " - " + getName.apply(record));
        }
    }

    private void searchForRecord(Scanner input, T[] records, String choice) {
        // Each ID uses the same index as its record in the array.
        String[] recordIds = new String[records.length];
        for (int index = 0; index < records.length; index++) {
            recordIds[index] = getId.apply(records[index]);
        }

        // Both binary searches require sorted IDs.
        boolean useBinarySearch = choice.equals("3") || choice.equals("4");
        if (useBinarySearch == true && Searches.isSorted(recordIds) == false) {
            System.out.println("Sort the " + recordType + "s before using binary search.");
            return;
        }

        System.out.print("Enter " + recordType + " ID (for example " + exampleId + "): ");
        if (input.hasNextLine() == false) {
            return;
        }

        String recordId = input.nextLine().trim();
        if (recordId.isEmpty()) {
            System.out.println("Enter an ID to search.");
            return;
        }

        int foundIndex;

        if (choice.equals("3")) {
            foundIndex = Searches.binarySearchIterative(recordIds, recordId);
        } else if (choice.equals("4")) {
            foundIndex = Searches.binarySearchRecursive(recordIds, recordId);
        } else {
            foundIndex = Searches.sequentialSearch(recordIds, recordId);
        }

        if (foundIndex == -1) {
            System.out.println("No matching " + recordType + " found.");
        } else {
            System.out.println("Found: " + getName.apply(records[foundIndex]));
        }
    }
}
