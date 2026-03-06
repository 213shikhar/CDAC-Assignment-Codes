public class Q10 {
    public static void main(String[] args) {
        int[] arr = {4, 7, 1, 0};
        int n = arr.length;
        System.out.print("Leaders: ");

        for (int i = 0; i < n; i++) {
            int j;
            for (j = i + 1; j < n; j++) {
                if (arr[i] <= arr[j])
                    break;
            }
            if (j == n)
                System.out.print(arr[i] + " ");
        }
    }
}