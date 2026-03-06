import java.util.Arrays;
public class Q8 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};
        int[] runningSum = new int[nums.length];
        runningSum[0] = nums[0];
        for (int i = 1; i < nums.length; i++)
            runningSum[i] = runningSum[i - 1] + nums[i];

        System.out.println(Arrays.toString(runningSum));
    }    
}
