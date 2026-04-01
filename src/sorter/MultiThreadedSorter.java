package sorter;

/**
 * Parallel merge sort.
 * <p>
 * Phase 1 – N sorting threads each sort a contiguous segment of the cloned array in parallel.
 * Phase 2 – A single merge thread sequentially folds those sorted segments into one sorted array.
 * <p>
 * Thread count defaults to the number of available logical processors.
 */
public final class MultiThreadedSorter implements Sorter {

    private final int threadCount;

    public MultiThreadedSorter() {
        this(Runtime.getRuntime().availableProcessors());
    }

    public MultiThreadedSorter(int threadCount) {
        if (threadCount < 1) throw new IllegalArgumentException("threadCount must be >= 1");
        this.threadCount = threadCount;
    }

    @Override
    public String name() {
        return "MultiThread-MergeSort (" + threadCount + " threads)";
    }

    @Override
    public int[] sort(int[] input) {
        int[] arr = input.clone();
        int n = arr.length;
        int chunks = Math.min(threadCount, n);
        int[] bounds = partitionBoundaries(n, chunks);

        Thread[] sortingThreads = new Thread[chunks];
        for (int i = 0; i < chunks; i++) {
            sortingThreads[i] = new Thread(new SortTask(arr, bounds[i], bounds[i + 1] - 1));
            sortingThreads[i].start();
        }

        for (Thread t : sortingThreads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Sorting interrupted", e);
            }
        }

        // Merge thread: fold sorted chunks left-to-right into arr[0..n-1]
        Thread mergeThread = new Thread(() -> {
            for (int i = 1; i < chunks; i++) {
                int mid = bounds[i] - 1;
                int right = bounds[i + 1] - 1;
                MergeSort.merge(arr, 0, mid, right);
            }
        });
        mergeThread.start();
        try {
            mergeThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Merge interrupted", e);
        }

        return arr;
    }

    /**
     * Returns an array of (chunks + 1) indices where bounds[i]..bounds[i+1]-1
     * defines the i-th segment. Remainder elements are distributed one per leading segment.
     */
    private static int[] partitionBoundaries(int n, int chunks) {
        int[] b = new int[chunks + 1];
        int base = n / chunks;
        int rem = n % chunks;
        b[0] = 0;
        for (int i = 0; i < chunks; i++) {
            b[i + 1] = b[i] + base + (i < rem ? 1 : 0);
        }
        return b;
    }
}
