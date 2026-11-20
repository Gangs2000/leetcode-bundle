import java.util.Arrays;
import java.util.Scanner;
import java.util.function.Function;

public class MinimumScorebyChangingTwoElements {
    public int minimizeSum(int[] nums) {
        // Sort the array
        Arrays.sort(nums);
        int case1 = nums[nums.length - 1] - nums[2];
        int case2 = nums[nums.length - 3] - nums[0];
        int case3 = nums[nums.length - 2] - nums[1];
        return Math.min(case1, Math.min(case2, case3));
    }

    public static void main(String[] args) {
        Scanner sc;
        int[] nums;
        try {
            sc = new Scanner(System.in);
            System.out.println("Enter length of nums array : ");
            int length = sc.nextInt();
            nums = new int[length];
            for (int i = 0; i < length; i++)
                nums[i] = sc.nextInt();
            Function<int[], Integer> function = new MinimumScorebyChangingTwoElements()::minimizeSum;
            System.out.println(function.apply(nums));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
