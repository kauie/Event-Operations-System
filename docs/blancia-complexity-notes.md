# Blancia's complexity and routing notes

## Venue navigation

The venue is an adjacency list. Each zone has a list of neighboring zones. A two-way walkway appears in both zones' lists.

Let V be the number of zones and E the number of walkways. Hash-map and hash-set lookups take constant time on average. Auxiliary space below refers to additional memory during the operation.

| Operation | Time | Auxiliary space | Reason |
| --- | --- | --- | --- |
| BFS visit order or route | O(V + E) | O(V) | Each reachable zone enters the visit list once. The search checks its neighbors, and the predecessor map lets it rebuild a route. |
| DFS visit order | O(V + E) | O(V) | DFS checks each reachable zone and its neighbors. The visited set and recursive call stack can each grow with the number of zones. |
| Crowd-aware route | O(V² + E) | O(V) | The search scans the known costs to choose each next zone, then checks that zone's neighbors. |
| Score an existing route with k zones | O(k) | O(1) | The method adds the entry cost of each zone after the starting zone. |

## Crowd-aware route scoring

Each walkway contributes one point, plus the crowd level of the zone being entered. The sample assumes nonnegative crowd levels. When there is no crowd reading for a zone, the app uses zero.

- With Lobby set to crowd level 3, the two-walkway route from Gate through Lobby to General Area A costs 5 points.
- The three-walkway route from Gate through Cafe and Patio to General Area A costs 3 points.
- BFS chooses the route with the fewest walkways. The crowd-aware search chooses the route with the lowest score under the current inputs.

The score uses a snapshot of crowd levels, which may change during an event. Each walkway has the same base cost, so the result does not account for different walking distances or speeds. It also treats a missing crowd level as zero, which can make an unmeasured zone look quieter than it is.

## Console data structures

| Feature | Structure | Time |
| --- | --- | --- |
| Incident logging and handling | Java `PriorityQueue` with `IncidentComparator` | O(log n) heap work to add or remove a report, where n is the number waiting. Higher severity comes first. Earlier time breaks ties. |
| Queue or admit a general attendee | Metoda's custom queue | O(1) to enqueue or dequeue after finding the attendee record. The menu scans the attendee array to find an ID in O(n) time. |
| Queue or admit a VIP or priority attendee | Metoda's custom min-heap | O(log p) heap work to insert or remove, where p is the number of priority attendees waiting. Earlier arrival breaks ties within a type. |
| Append or show attendee history | Metoda's custom linked list | O(1) to append after locating the list. Showing k activities takes O(k) time and O(k) extra space because the iterator makes a copy. |
| Find, add, or remove a ticket ID | Metoda's custom BST | O(h), where h is the tree height. In an unbalanced tree, h can grow to the number of ticket IDs. |
| Undo a ticket ID change | Metoda's custom stack and BST | O(1) to read and pop the latest action, plus O(h) to reverse the change in the BST. |

The record menu builds an array of IDs and checks that it is sorted before binary search. Those preparation steps take O(n) time and O(n) extra space. The binary search itself takes O(log n) time.

## Test evidence

The [console test transcript](blancia-console-test-results.txt) shows the two proposed routes, ticket undo, attendee registration, sorting and searching, admission order, activity history, and incident priority.
