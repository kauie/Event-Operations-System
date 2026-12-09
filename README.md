# Event Operations System

Team 11's Java project for ticket inventory, attendee registration, general and VIP admission, venue navigation, and incident logging.

## Run the app

Use JDK 11 or newer. Open PowerShell in the project folder and run:

```powershell
$sources = Get-ChildItem -Path src,test -Recurse -File -Filter '*.java' |
    Where-Object { $_.FullName -notlike '*\out\*' } |
    Select-Object -ExpandProperty FullName

javac --release 11 -d out $sources
java -cp out app.Main
```

Choose `1` or `2` to compare BFS and DFS. Choose `3` to see how crowding can change the suggested route. Use `4` to log an incident and `5` to handle the highest-priority report. Choose `0` to exit.

## Run the tests

After compiling, run:

```powershell
java -cp out graph.VenueGraphTest
java -cp out graph.RouteHeuristicTest
java -cp out app.IncidentQueueTest
java -cp out AlgoTests
```

## Run the sorting benchmark

```powershell
java -cp out bench.BenchmarkRunner
```

See [benchmark results](docs/benchmark_results.md) for the recorded timings.