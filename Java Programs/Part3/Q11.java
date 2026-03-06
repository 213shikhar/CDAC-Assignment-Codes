import java.util.Arrays;
public class Q11 {
    public static void main(String[] args) {
        int[] nums = new int[args.length];
        for (int i = 0; i < args.length; i++)
            nums[i] = Integer.parseInt(args[i]);
        Arrays.sort(nums);
        System.out.println("Sorted numbers: " + Arrays.toString(nums));
    }    
}
