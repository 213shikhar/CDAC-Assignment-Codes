public class SearchingAlgos {
    // iterative
    static void linearSearchIterative(int arr[], int key){
        for(int i = 0; i<arr.length; i++){
            if(arr[i] == key){
                System.out.println(i);
                break;
            }
            if(i==arr.length){
                System.out.println("Element not found!");
            }
        }
    }

    static int binarySearchIterative(int[] arr, int target) {
        bubbleSort(arr);
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            }
            else if (arr[mid] < target) {
                left = mid + 1;  // search right half
            }
            else {
                right = mid - 1; // search left half
            }
        }
        return -1; // not found
    }

    // recursive
    static int linearSearchRecursive(int[] arr, int target, int index) {
        if (index == arr.length) {
            return -1; // not found
        }
        if (arr[index] == target) {
            return index;
        }
        return linearSearchRecursive(arr, target, index + 1);
    }

    static int binarySearchRecursive(int[] arr, int target, int left, int right) {
        bubbleSort(arr);
        if (left > right) {
            return -1;
        }
        int mid = left + (right - left) / 2;
        if (arr[mid] == target) {
            return mid;
        }
        if (target < arr[mid]) { // Search left half
            return binarySearchRecursive(arr, target, left, mid - 1);
        }
        else { // Search right half
            return binarySearchRecursive(arr, target, mid + 1, right);
        }
    }

    static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {23, 18, 46, 39, 28, 21, 9};
        linearSearchIterative(arr, 39);
        System.out.println(linearSearchRecursive(arr, 18, 0));
        System.out.println(binarySearchIterative(arr, 46));
        System.out.println(binarySearchRecursive(arr, 21, 0, arr.length-1));
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Data Structures\Searching> java SearchingAlgos      
3
1
6
2 */