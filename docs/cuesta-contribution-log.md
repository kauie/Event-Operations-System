# Contribution Log - Cuesta

## Member Information

- GitHub username: JemSmut
- Team: 11
- Project: Event Operations System
- Branch: `cuesta`
- Assigned modules: Sorting, searching, and benchmarking
- Assigned issues: #5, #6, and #7

## Contributions

- Implemented Bubble, Selection, Insertion, Merge, and Quick Sort in `src/algo/Sorts.java`.
- Implemented sequential, iterative binary, and recursive binary search in `src/algo/Searches.java`.
- Created `test/AlgoTests.java` to test sorting and searching algorithms.
- Created `src/bench/BenchmarkRunner.java` to compare the five sorting algorithms using different input sizes and conditions.
- Added `src/algo/RecordExplorer.java` for sorting and searching attendee and event records.
- Simplified the sorting and searching code while retaining the existing test results.
- Recorded benchmark results and prepared the complexity and benchmark report.
- Added a screenshot of the algorithm test results.

## Commit History

| Commit ID | Description |
|---|---|
| `2a46c0c` | Add five sorting algorithms |
| `9dca518` | Add sequential and binary search |
| `4467f69` | Add tests for sorting and searching |
| `aa3be56` | Add benchmark runner for the five sorts |
| `fe8bae7` | Add benchmark results from my machine |
| `dd77516` | Add sort and search menu for attendee and event records |
| `5ca2f39` | Shorten sorting and searching code |
| `c14c823` | Update benchmark results after code cleanup |
| `7573a73` | Add complexity and benchmark report |
| `c4fc02c` | Add algorithm test evidence |

Total meaningful commits recorded: 10.

Two additional practice commits (`a3f4843` and `906f8ee`) are not included in this count. I also used an earlier GitHub account during the initial stages of the project.

## Pull Requests

| Pull request | Contribution | Status |
|---|---|---|
| #15 | Sorting, searching, tests, and benchmark | Merged |
| #22 | Record explorer, simplified algorithms, updated benchmark results, and report | Merged |

The algorithm test evidence has been pushed to `cuesta` and is awaiting inclusion in `main`.

## Testing and Improvements

- Algorithm test results: 93 passed, 0 failed.
- Compiled the Java source files together to resolve package-related compilation problems.
- Re-ran the algorithm tests after simplifying the code.
- Re-ran the benchmark after updating the sorting algorithms.
- Benchmark input sizes: 1,000, 5,000, and 20,000 elements.
- Input conditions: random, sorted, and reverse sorted.

## Supporting Files

- [Algorithm test evidence](algorithm_test_results.PNG)
- [Benchmark results](benchmark_results.md)
- [Complexity and benchmark report](complexity_and_benchmark_report.md)

