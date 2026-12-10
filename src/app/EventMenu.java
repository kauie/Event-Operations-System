package app;

import data.SampleData;
import java.util.Scanner;
import model.Event;

public class EventMenu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        showMenu(input, createDemoEvents());
        input.close();
    }

    static Event[] createDemoEvents() {
        // Load the shared records as an array for the sorting algorithms.
        return SampleData.createEvents().toArray(new Event[0]);
    }

    public static void showMenu(Scanner input, Event[] events) {
        // Tell the shared menu how to read an Event's ID and name.
        RecordMenu<Event> menu = new RecordMenu<>("event", "2", Event::getId, Event::getName);
        menu.showMenu(input, events);
    }
}
