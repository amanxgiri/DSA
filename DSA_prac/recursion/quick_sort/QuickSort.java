class QuickSort {

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int pivot_idx = low;

        for (int i = low; i < high; i++) {
            if (arr[i] <= pivot) {
                swap(arr, i, pivot_idx);
                pivot_idx++;
            }
        }
        swap(arr, pivot_idx, high);
        return pivot_idx;
    }

    public static void QuickSort(int[] arr, int low, int high) {
        if (low >= high) {
            return;
        }
        int pivot_idx = partition(arr, low, high);
        QuickSort(arr, low, pivot_idx - 1);
        QuickSort(arr, pivot_idx + 1, high);
    }

    public static void main(String args[]) {
        int[] arr = { 5, 2, 46, 7, 68, 34 };
        QuickSort(arr, 0, arr.length - 1);
        System.out.print("Sorted Array: ");
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}