# Team 11 contribution log - Blancia

- Member: Blancia (`@kauie`)
- Feature branch: `blancia`
- Assigned work: Venue graph, BFS and DFS, crowd-aware routing, incident priority queue, and console integration.
- Status recorded on 10 December 2026.

## Modules completed

- Built the venue graph with two-way walkways, BFS and DFS visit orders, BFS routes, and crowd-aware routes.
- Connected the incident queue to the console. More severe reports are handled first. Earlier reports go first when severity ties.
- Connected Cuesta's five sorting and three searching algorithms to the event and attendee menus.
- Connected Metoda's custom data structures to the ticket ID and admission menus. The BST handles ticket ID listing, search, addition, and removal. The stack reverses the latest ticket ID change. The queue handles general admission, the heap handles VIP and priority admission, and the linked list records attendee activity.
- Added attendee registration and shared the new records with search and admission.
- Wrote run and test instructions for the README and added a repeatable console test.

## Meaningful commits

| Commit | Work | Status |
| --- | --- | --- |
| `46140f5` | Add venue zones and two-way walkways | Merged |
| `8ccc56b` | Add breadth-first venue traversal | Merged |
| `4da87bc` | Add shortest venue routes with BFS | Merged |
| `074fdac` | Add depth-first venue traversal | Merged |
| `01fa559` | Add crowd-aware venue route suggestions | Merged |
| `d3f4064` | Add console menu for venue navigation | Merged |
| `c8dfcab` | Add DFS and crowd-aware routes to the console menu | Merged |
| `9f280af` | Add initial venue graph tests | Merged |
| `597476e` | Add plain Java checks for venue navigation and crowd-aware routes | Merged |
| `06e05ea` | Add incident priority queue and console options | Merged |
| `f06432d` | Remove temporary test files | Merged from `cleanup-test-files` |
| `a794cdd` | Document how to run and test the app | Pushed, PR open |
| `0dbd7d3` | Add event sorting and searching menu | Local |
| `45ac8b5` | Connect event sorting and searching to the main menu | Local |
| `8e0103c` | Add attendee sorting and searching to the console menu | Local |
| `2dff28e` | Add BST ticket lookup to the main menu | Local |
| `bdc9393` | Add and remove ticket IDs using the BST | Local |
| `573eb6d` | Connect general and priority admission to the console menu | Local |
| `7747486` | Show attendee activity using the custom linked list | Local |
| `93b1c2e` | Undo ticket changes using the custom stack | Local |
| `c7d2b21` | Connect attendee registration to search and admission | Local |
| `f9412d9` | Add console integration test and submission evidence | Local |

## Pull requests

- [PR #18 - Add venue navigation and incident priority queue](https://github.com/kauie/Event-Operations-System/pull/18) merged into `main`.
- [PR #19 - Document how to run and test the app](https://github.com/kauie/Event-Operations-System/pull/19) is open and awaiting teammate review.
- [PR #16 - Remove temporary test files](https://github.com/kauie/Event-Operations-System/pull/16) merged into `main` from `cleanup-test-files`.

## Tests written and evidence

- [VenueGraphTest.java](../test/VenueGraphTest.java) checks BFS and DFS visit order and routes with same, disconnected, or unknown destinations. All five checks passed.
- [RouteHeuristicTest.java](../test/RouteHeuristicTest.java) checks route scoring and how crowding changes the selected route. All three checks passed.
- [IncidentQueueTest.java](../test/IncidentQueueTest.java) checks severity ordering, report-time ties, and an empty queue.
- [ConsoleFlowTest.ps1](../test/ConsoleFlowTest.ps1) passed all six console checks using the shared data structures from `metoda`. See the [test evidence and console transcript](blancia-console-test-results.txt).

## Fixes and safeguards

- Blocked binary search before the records are sorted by ID.
- Handled unknown and disconnected zones and invalid menu choices.
- Rejected duplicate ticket IDs, duplicate registrations, and repeated admission attempts.
- Handled empty admission and incident queues and protected against undoing an empty history or a failed ticket change.

## Integration status

The later console commits were tested locally with the data structures from `metoda`. After those structures reach `main`, retest from the shared sources and open the integration PR for teammate review.
