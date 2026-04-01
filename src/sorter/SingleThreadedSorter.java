package sorter;

public final class SingleThreadedSorter implements Sorter {

    @Override
    public String name() {
        return "SingleThread-MergeSort";
    }

    @Override
    public int[] sort(int[] input) {
        int[] arr = input.clone();
        MergeSort.sort(arr, 0, arr.length - 1);
        return arr;
    }
}
