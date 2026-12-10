# Event Operations System

Team 11's Java console app for venue navigation, event and attendee records, ticket IDs, admission, and incident reports. The app loads sample records at startup.

## Run the app

Use Git and JDK 11 or newer. Open PowerShell in the folder where you want to save the project, then run:

```powershell
git clone https://github.com/kauie/Event-Operations-System.git
cd Event-Operations-System
```

Compile and run the app from that folder:

```powershell
$sources = git ls-files -- '*.java'
javac --release 11 -d out $sources
java -cp out app.Main
```

## Quick demo

| Main-menu option | What to try |
| --- | --- |
| `1` or `2` | Compare BFS and DFS visit orders starting at Gate. |
| `3` | Compare two routes from Gate to General Area A. The shortest route goes through Lobby. The crowd-aware route goes through Cafe and Patio. |
| `4` and `5` | Log an incident in a zone such as Gate and handle the highest-priority report. For a sample report time, enter `2026-12-10T09:30`. |
| `6` or `7` | Sort and search event or attendee records by ID. Try event `2` for Science Convention or attendee `1` for Alex Santos. |
| `8` | List or find ticket IDs, add or remove an ID, and undo the last ticket change. |
| `9` | Queue attendee `3`, then attendee `1`. Admit twice to see Alex (VIP) enter before John (general admission). Use option `3` inside the admission menu to view activity. |
| `10` | For the demo, open option `8` and choose `3` to add ticket `21`. Go back to the main menu, choose `10`, and register attendee `21` with ticket `21`. |
| `11` | Run the sorting benchmark across five algorithms, three input sizes, and three input conditions. |

Choose `0` to go back from a submenu or exit from the main menu.

## Run the tests

After compiling, run the console test and the sample-data and algorithm tests:

```powershell
.\test\ConsoleFlowTest.ps1
java -cp out data.SampleDataTest
java -cp out AlgoTests
```

- [System diagram](docs/system-diagram.md)
- [Console test evidence](docs/blancia-console-test-results.txt)
- [Complexity and benchmark report](docs/complexity_and_benchmark_report.md)
- [Venue routing and complexity notes](docs/blancia-complexity-notes.md)
- [Benchmark timings](docs/benchmark_results.md)
