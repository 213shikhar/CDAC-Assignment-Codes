import java.util.Scanner;
public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1, 2, 3, 4, 5};
        System.out.print("Enter element to search (K): ");
        int k = sc.nextInt();

        int low = 0, high = arr.length - 1, mid, pos = -1;

        while (low <= high) {
            mid = (low + high) / 2;
            if (arr[mid] == k) {
                pos = mid;
                break;
            } else if (arr[mid] < k)
                low = mid + 1;
            else
                high = mid - 1;
        }

        if (pos != -1)
            System.out.println("Element found at index: " + pos);
        else
            System.out.println("Element not found.");
        sc.close();
    }
}