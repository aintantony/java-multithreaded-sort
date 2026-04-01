import benchmark.BenchmarkRunner;
import sorter.MultiThreadedSorter;
import sorter.SingleThreadedSorter;

import java.util.Arrays;

public class Main {

    private static final int[] BENCHMARK_SIZES = {
            10_000, 100_000, 500_000, 1_000_000, 2_000_000
    };

    public static void main(String[] args) {
        demo();
        System.out.println();
        new BenchmarkRunner().run(BENCHMARK_SIZES);
    }

    /**
     * Tiny smoke-test that prints the sorted array so the parent thread output is visible.
     */
    private static void demo() {
        int[] input = {7, 12, 19, 3, 18, 4, 2, 6, 15, 8};

        System.out.println("=== Demo (matches Figure 1 example) ===");
        System.out.println("Input  : " + Arrays.toString(input));

        int[] singleOut = new SingleThreadedSorter().sort(input);
        System.out.println("Single : " + Arrays.toString(singleOut));

        int[] multiOut = new MultiThreadedSorter().sort(input);
        System.out.println("Multi  : " + Arrays.toString(multiOut));
    }
}
