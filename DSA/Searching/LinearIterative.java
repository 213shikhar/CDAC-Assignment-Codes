public class LinearIterative {
    static void linearSearch(int arr[], int key){
        for(int i = 0; i<arr.length; i++){
            if(arr[i] == key){
                System.out.println("Element found at position: "+(i+1));
                break;
            }
            if(i==arr.length){
                System.out.println("Element not found!");
            }
        }
    }
    public static void main(String[] args) {
        int[] arr = {23, 18, 46, 39, 28, 21, 9};
        linearSearch(arr, 39);
    }
}