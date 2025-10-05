package cli;

import algorithms.InsertionSort;
import metrics.PerformanceTracker;

import java.util.Arrays;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) {
        int[] sizes = {100, 1000, 5000, 10000};
        Random rnd = new Random();

        for (int n : sizes) {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = rnd.nextInt(100000);

            PerformanceTracker tracker = new PerformanceTracker();
            InsertionSort sorter = new InsertionSort(tracker);

            int[] copy = Arrays.copyOf(arr, arr.length);
            long start = System.nanoTime();
            sorter.sort(copy);
            long time = System.nanoTime() - start;

            System.out.printf("n=%d time=%.3f ms %s%n",
                    n, time / 1e6, tracker);
        }
    }
}
