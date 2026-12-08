package bench;

import algo.Searches;
import algo.Sorts;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.function.Consumer;


public class BenchmarkRunner {

    private static final int[] SIZES = {1_000, 5_000, 20_000};
    private static final String[] CONDITIONS = {"random", "sorted", "reverse sorted"};
    private static final int RUNS = 3;
    private static final long SEED = 42L;

    public static void main(String[] args) {
        Map<String, Consumer<Integer[]>> sorters = new LinkedHashMap<>();
        sorters.put("Bubble", Sorts::bubbleSort);
        sorters.put("Selection", Sorts::selectionSort);
        sorters.put("Insertion", Sorts::insertionSort);
        sorters.put("Merge", Sorts::mergeSort);
        sorters.put("Quick", Sorts::quickSort);

        printEnvironment();
        System.out.println("| Algorithm | n | Input condition | Avg time (ms) |");
        System.out.println("|---|---|---|---|");

        for (String condition : CONDITIONS) {
            for (int n : SIZES) {
                Integer[] base = makeInput(n, condition);
                for (Map.Entry<String, Consumer<Integer[]>> entry : sorters.entrySet()) {
                    double ms = timeSort(entry.getValue(), base);
                    System.out.printf("| %s | %d | %s | %.3f |%n", entry.getKey(), n, condition, ms);
                }
            }
        }
    }

    //Average time in milliseconds
    private static double timeSort(Consumer<Integer[]> sorter, Integer[] base) {
        sorter.accept(Arrays.copyOf(base, base.length));

        long totalNanos = 0;
        for (int run = 0; run < RUNS; run++) {
            Integer[] copy = Arrays.copyOf(base, base.length);
            long start = System.nanoTime();
            sorter.accept(copy);
            long end = System.nanoTime();
            totalNanos += (end - start);

            if (!Searches.isSorted(copy, Comparator.<Integer>naturalOrder())) {
                throw new IllegalStateException("A sort returned unsorted output!");
            }
        }
        return totalNanos / (double) RUNS / 1_000_000.0;
    }

    private static Integer[] makeInput(int n, String condition) {
        Integer[] a = new Integer[n];
        Random rnd = new Random(SEED);
        for (int i = 0; i < n; i++) {
            if (condition.equals("random")) {
                a[i] = rnd.nextInt(n * 10);
            } else if (condition.equals("sorted")) {
                a[i] = i;
            } else {
                a[i] = n - i;
            }
        }
        return a;
    }

    private static void printEnvironment() {
        System.out.println("Benchmark environment");
        System.out.println("- Java: " + System.getProperty("java.version"));
        System.out.println("- OS: " + System.getProperty("os.name"));
        System.out.println("- CPU cores: " + Runtime.getRuntime().availableProcessors());
        System.out.println("- Runs per result: " + RUNS + " (after 1 warm-up), random seed: " + SEED);
        System.out.println();
    }
}
