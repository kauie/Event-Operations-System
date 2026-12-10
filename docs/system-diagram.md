# Event Operations System diagram

```mermaid
flowchart LR
    Data["SampleData<br/>Events, attendees, tickets, and zones"]
    Main["Main<br/>Console menu"]

    Data -->|Startup records| Main
    Main --> Venue["Venue navigation<br/>VenueGraph and RouteHeuristic<br/>BFS, DFS, and crowd-aware routes"]
    Main --> Records["Events and attendees<br/>RecordMenu, Sorts, and Searches<br/>Register, sort, and find records"]
    Main --> Tickets["Tickets<br/>TicketMenu<br/>BST for ticket IDs and stack for undo"]
    Main --> Admission["Admission and history<br/>AdmissionMenu<br/>Queue, min-heap, and linked list"]
    Main --> Incidents["Incident reports<br/>IncidentQueue<br/>PriorityQueue orders reports by severity and time"]
    Main --> Benchmark["Sorting benchmark<br/>BenchmarkRunner<br/>Measures the five sorting algorithms"]
```

Registration and admission check ticket IDs against the same inventory. Incident reporting checks the location against the venue graph.
