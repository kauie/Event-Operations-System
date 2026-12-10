# Sorting and Searching: Complexity and Benchmark Report

Team 11 Event Operations System, algorithms module (`Sorts.java`, `Searches.java`, `BenchmarkRunner.java`).

The five sorts follow their expected Big-O behavior on all three input conditions. Merge Sort and Quick Sort were far faster than the three O(n²) sorts at n = 20,000, and the best and worst cases of Bubble and Insertion Sort showed up clearly on sorted and reverse-sorted input.

## 1. Test setup

| Item | Value |
|---|---|
| Java version | 25.0.2 |
| Operating system | Windows 10 |
| CPU cores | 4 |
| Input sizes | 1,000 / 5,000 / 20,000 `Integer` values |
| Input conditions | random (seed 42), already sorted, reverse sorted |
| Fairness | one input array per size and condition; every algorithm sorted its own identical copy |
| Timing | `System.nanoTime()`, one untimed warm-up run, then the average of 3 timed runs |
| Check | after every run the result was verified to be sorted |

The full output is saved in `docs/benchmark_results.md`.

## 2. Measured results

Average time in milliseconds. Lower is faster.

### Random input

| Algorithm | n = 1,000 | n = 5,000 | n = 20,000 |
|---|---|---|---|
| Bubble | 3.674 | 60.891 | 1192.767 |
| Selection | 3.392 | 24.573 | 401.423 |
| Insertion | 6.342 | 24.978 | 324.717 |
| Merge | 0.292 | 4.377 | 14.815 |
| Quick | 0.191 | 0.598 | 2.518 |

### Already sorted input

| Algorithm | n = 1,000 | n = 5,000 | n = 20,000 |
|---|---|---|---|
| Bubble | 0.001 | 0.011 | 0.025 |
| Selection | 0.963 | 24.543 | 397.005 |
| Insertion | 0.006 | 0.031 | 0.104 |
| Merge | 0.075 | 0.471 | 2.100 |
| Quick | 0.040 | 0.231 | 1.121 |

### Reverse sorted input

| Algorithm | n = 1,000 | n = 5,000 | n = 20,000 |
|---|---|---|---|
| Bubble | 4.088 | 49.870 | 806.928 |
| Selection | 0.968 | 24.596 | 417.896 |
| Insertion | 1.379 | 31.389 | 580.322 |
| Merge | 0.079 | 0.406 | 2.195 |
| Quick | 0.043 | 0.272 | 1.175 |

## 3. Big-O analysis

### Sorting algorithms (n = number of items)

| Algorithm | Best | Average | Worst | Auxiliary space | Stable |
|---|---|---|---|---|---|
| Bubble | O(n) | O(n²) | O(n²) | O(1) | Yes |
| Selection | O(n²) | O(n²) | O(n²) | O(1) | No |
| Insertion | O(n) | O(n²) | O(n²) | O(1) | Yes |
| Merge | O(n log n) | O(n log n) | O(n log n) | O(n) | Yes |
| Quick | O(n log n) | O(n log n) | O(n²) | O(log n) | No |

Bubble Sort reaches its O(n) best case because it stops when a full pass makes no swaps. Merge Sort needs O(n) extra space for its temporary array. Quick Sort uses the middle item as the pivot, so sorted and reverse-sorted input do not cause its O(n²) worst case.

### Searching algorithms

| Algorithm | Time | Auxiliary space | Needs sorted data |
|---|---|---|---|
| Sequential search | O(n) | O(1) | No |
| Binary search (iterative) | O(log n) | O(1) | Yes |
| Binary search (recursive) | O(log n) | O(log n), the call stack | Yes |

The sort and search menu (`RecordExplorer`) copies the record list into an array before sorting, which costs O(n) extra space and leaves the original list unchanged.

## 4. Do the results match the Big-O?

Yes. The main observations:

- **The O(n²) sorts grew much faster than the O(n log n) sorts.** On random input at n = 20,000, Bubble Sort took 1192.8 ms, about 80 times longer than Merge Sort (14.8 ms) and about 470 times longer than Quick Sort (2.5 ms).
- **Growth rates match the predictions.** When n grew 4 times (5,000 to 20,000) on random input, Bubble grew about 19.6 times, Selection about 16.3 times and Insertion about 13 times, close to the 16 times that O(n²) predicts. Merge grew about 3.4 times and Quick about 4.2 times, close to the roughly 4.7 times predicted for O(n log n).
- **Best cases appeared on sorted input.** Bubble Sort (0.025 ms) and Insertion Sort (0.104 ms) were almost instant at n = 20,000, which is their O(n) best case.
- **Selection Sort does not care about the input order.** It took 401.4 ms on random, 397.0 ms on sorted and 417.9 ms on reverse input at n = 20,000, because it always makes about n²/2 comparisons.
- **Reverse input is the worst case for Insertion Sort.** It took 580.3 ms on reverse input against 324.7 ms on random input (about 1.8 times longer), because every item has to move all the way to the front.
- **Merge and Quick Sort stayed fast on every condition.** Quick Sort was the fastest overall at n = 20,000 (1.1 to 2.5 ms).

Two results look odd at first. Bubble Sort was faster on reverse input (806.9 ms) than on random input (1192.8 ms) even though reverse is its worst case. This is probably because the computer can predict the comparisons better in a perfectly reversed array, but this was not tested. At n = 1,000, Insertion Sort (6.3 ms) was slower than Bubble Sort (3.7 ms), the opposite of the n = 20,000 result. Small inputs finish in a few milliseconds, so start-up effects have a bigger share of the time.

## 5. Searching: when is binary search worth it?

Binary search is O(log n) but only works on sorted data. Sorting first costs O(n log n) with Merge Sort, so for a single search, sequential search (O(n)) is cheaper. Binary search pays off when the same sorted data is searched many times. The sort and search menu sorts a copy by ID and checks that the data is sorted before using binary search, and it also runs sequential search so the results can be compared.

## 6. Limitations

- All numbers come from one computer, with the average of only 3 runs, so small differences between algorithms should not be over-read.
- Java speeds up code while it runs, so the first run of anything is slower. One warm-up run reduces this but does not remove it.
- The benchmark sorts `Integer` values only. Sorting attendee and event records adds the cost of the comparator, so the times would be higher.
- Quick Sort uses a simple partition, so a large number of equal values could slow it toward O(n²). The benchmark did not include that case.
- Only the sorting algorithms were timed. The searches are analyzed with Big-O only.
