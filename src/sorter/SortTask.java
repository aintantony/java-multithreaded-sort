package sorter;

final class SortTask implements Runnable {

    private final int[] array;
    private final int left;
    private final int right;

    SortTask(int[] array, int left, int right) {
        this.array = array;
        this.left = left;
        this.right = right;
    }

    @Override
    public void run() {
        MergeSort.sort(array, left, right);
    }
}
