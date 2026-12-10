package app;

import java.util.Scanner;
import model.Event;

public class EventMenu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        showMenu(input, createDemoEvents());
        input.close();
    }

    static Event[] createDemoEvents() {
        // Start unsorted so the demo can show the binary search check.
        return new Event[] {
            new Event("E03", "Music Night", "2026-12-13", "Hall", 120),
            new Event("E01", "Art Fair", "2026-12-11", "Lobby", 80),
            new Event("E02", "Food Fest", "2026-12-12", "Patio", 100)
        };
    }

    public static void showMenu(Scanner input, Event[] events) {
        // Tell the shared menu how to read an Event's ID and name.
        RecordMenu<Event> menu = new RecordMenu<>("event", "E02", Event::getId, Event::getName);
        menu.showMenu(input, events);
    }
}
