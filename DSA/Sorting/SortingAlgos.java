public class SortingAlgos {
    
    static void insertionSort(int[] arr){
        for(int i=1; i<arr.length; i++){
            int key=arr[i];
            int j = i - 1;
            //shifting
            while(j>=0 && arr[j]>key){
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;

            // Find the minimum element in unsorted part
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // Swap
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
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

    static void quickSort(int[] arr, int low, int high){
        if (low < high) { 
            int pivot = arr[low];
            int p = low + 1;
            int q = high;
            int t;
            while (p <= q) { 
                while (p <= high && arr[p] <= pivot) { 
                    p++;
                }
                while (q > low && arr[q] >= pivot) { 
                    q--;
                }
                if (p < q) { 
                    // swap a[p] -> a[q]
                    t = arr[p];
                    arr[p] = arr[q];
                    arr[q] = t;
                }
            }
            t = arr[low];
            arr[low] = arr[q];
            arr[q] = t;
            quickSort(arr, low, q - 1); // left part
            quickSort(arr, q + 1, high); // right part
        }
    }
    static void mergeSort(int[] arr, int left, int right){
        if(left < right){
            int mid = (left + right)/2;

            // recursion on left
            mergeSort(arr, left, mid);

            // recursion on right
            mergeSort(arr, mid+1, right);
            
            // merging the 2 halves
            merge(arr, left, mid, right);
        }
    }

    static void merge(int arr[], int left, int mid, int right){
        // allocating size for subarrays
        int n1 = mid - left + 1;
        int n2 = right - mid+1;
        
        // creating two subarrays	
        int L[] = new int[n1];
        int R[] = new int[n2];

        // copying
        for(int i=0; i<n1; i++){
            L[i] = arr[left + i];
        }
        for(int j=0; j<n2; j++){
            R[j] = arr[mid+1+j];
        }

        // compare and add to original arr

        // add remaining elements
        
    }

    public static void main(String[] args) {
        int [] arr = {34, 18, 30, 24, 11, 39};

        quickSort(arr, 0, arr.length-1);
        System.out.println("\nquick sort");
        for(int i=0; i<arr.length-1; i++){
            System.out.print(arr[i]+" ");
        }

        insertionSort(arr);
        System.out.println("\ninsertion sort");
        for(int i=0; i<arr.length-1; i++){
            System.out.print(arr[i]+" ");
        }
        bubbleSort(arr);
        System.out.println("\nbubble sort");
        for(int i=0; i<arr.length-1; i++){
            System.out.print(arr[i]+" ");
        }
        selectionSort(arr);
        System.out.println("\nselection sort");
        for(int i=0; i<arr.length-1; i++){
            System.out.print(arr[i]+" ");
        }
    }
}