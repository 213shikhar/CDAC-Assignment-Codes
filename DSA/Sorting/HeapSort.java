public class HeapSort {
    // Main function to perform heap sort
    public static void heapSort(int[] arr) {
        int n = arr.length;
        // Step 1: Build max heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
        // Step 2: Extract elements one by one
        for (int i = n - 1; i > 0; i--) {
            // Move current root to end
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            // Call max heapify on the reduced heap
            heapify(arr, i, 0);
        }
    }
    // Heapify (ensure max-heap property)
    private static void heapify(int[] arr, int heapSize, int i) {
        int largest = i;      // Initialize largest as root
        int left = 2 * i + 1; // Left child index
        int right = 2 * i + 2; // Right child index
        // If left child is larger
        if (left < heapSize && arr[left] > arr[largest]) {
            largest = left;
        }
        // If right child is larger
        if (right < heapSize && arr[right] > arr[largest]) {
            largest = right;
        }
        // If largest is not root, swap and continue heapifying
        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            heapify(arr, heapSize, largest);
        }
    }
    // Utility function to print the array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6, 7};

        System.out.println("Original Array:");
        printArray(arr);

        heapSort(arr);

        System.out.println("Sorted Array:");
        printArray(arr);
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Data Structures\Sorting> java HeapSort
Original Array:
12 11 13 5 6 7 
Sorted Array:
5 6 7 11 12 13 */