package benchmark;

public record BenchmarkResult(
        String sorterName,
        int arraySize,
        long elapsedMs
) {

    @Override
    public String toString() {
        return String.format("%-45s | size=%,10d | avg=%,6d ms", sorterName, arraySize, elapsedMs);
    }
}
