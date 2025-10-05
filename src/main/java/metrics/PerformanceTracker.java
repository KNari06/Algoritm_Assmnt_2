package metrics;

public class PerformanceTracker {
    private long comparisons;
    private long assignments;

    public void incrementComparisons() {
        comparisons++;
    }

    public void incrementAssignments() {
        assignments++;
    }

    public void reset() {
        comparisons = 0;
        assignments = 0;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getAssignments() {
        return assignments;
    }

    @Override
    public String toString() {
        return "comparisons=" + comparisons + ", assignments=" + assignments;
    }
}
