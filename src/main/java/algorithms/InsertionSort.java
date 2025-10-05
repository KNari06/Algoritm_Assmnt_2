package algorithms;

import metrics.PerformanceTracker;

public class InsertionSort {
    private final PerformanceTracker tracker;

    public InsertionSort(PerformanceTracker tracker) {
        this.tracker = tracker;
    }

    public void sort(int[] arr) {
        if (arr == null || arr.length <= 1) return;

        // Оптимизация: проверка, если массив уже отсортирован
        boolean sorted = true;
        for (int i = 1; i < arr.length; i++) {
            tracker.incrementComparisons();
            if (arr[i] < arr[i - 1]) {
                sorted = false;
                break;
            }
        }
        if (sorted) return;

        // Основной алгоритм
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            tracker.incrementAssignments();

            while (j >= 0) {
                tracker.incrementComparisons();
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    tracker.incrementAssignments();
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
            tracker.incrementAssignments();
        }
    }
}
