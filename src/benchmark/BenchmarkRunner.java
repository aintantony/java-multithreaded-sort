package benchmark;

import sorter.MultiThreadedSorter;
import sorter.SingleThreadedSorter;
import sorter.Sorter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class BenchmarkRunner {

    private static final int WARMUP_RUNS = 2;
    private static final int MEASURE_RUNS = 3;
    private static final Random RNG = new Random(42L);

    public List<BenchmarkResult> run(int[] sizes) {
        printHardwareInfo();

        List<Sorter> sorters = List.of(
                new SingleThreadedSorter(),
                new MultiThreadedSorter()
        );

        List<BenchmarkResult> results = new ArrayList<>();

        for (int size : sizes) {
            int[] original = randomArray(size);
            System.out.printf("%n=== size = %,d ===%n", size);

            for (Sorter sorter : sorters) {
                for (int w = 0; w < WARMUP_RUNS; w++) sorter.sort(original);

                long totalNs = 0;
                for (int m = 0; m < MEASURE_RUNS; m++) {
                    long t0 = System.nanoTime();
                    int[] out = sorter.sort(original);
                    totalNs += System.nanoTime() - t0;
                    assertSorted(out);
                }

                long avgMs = (totalNs / MEASURE_RUNS) / 1_000_000;
                BenchmarkResult r = new BenchmarkResult(sorter.name(), size, avgMs);
                results.add(r);
                System.out.println(r);
            }
        }

        System.out.println("\n=== Summary ===");
        results.forEach(System.out::println);

        return results;
    }

    private static int[] randomArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = RNG.nextInt(Integer.MAX_VALUE);
        return arr;
    }

    private static void assertSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1])
                throw new AssertionError("Sort verification failed at index " + i);
        }
    }

    private static void printHardwareInfo() {
        Runtime rt = Runtime.getRuntime();
        System.out.println("OS          : " + System.getProperty("os.name") + " " + System.getProperty("os.version"));
        System.out.println("JVM         : " + System.getProperty("java.version"));
        System.out.println("Logical CPUs: " + rt.availableProcessors());
        System.out.printf("Max heap    : %,d MB%n", rt.maxMemory() / (1024 * 1024));
    }
}
