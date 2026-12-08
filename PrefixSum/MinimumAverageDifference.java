import java.util.Arrays;
import java.util.Scanner;
import java.util.function.Function;

public class MinimumAverageDifference {
    public int minimumAverageDifference(int[] nums) {
        long prefixSum = Arrays.stream(nums).boxed().map(Long::valueOf).reduce(0l, (a, b) -> a + b);
        int index = 0, minIndex = 0;
        long currentWindowSum = 0l, minAvgResult = Long.MAX_VALUE;
        while (index < nums.length) {
            currentWindowSum += nums[index++];
            long result = (index == nums.length) ? prefixSum / nums.length
                    : Math.abs((currentWindowSum / (index)) - ((prefixSum - currentWindowSum) / (nums.length - index)));
            if (minAvgResult > result) {
                minAvgResult = result;
                minIndex = index - 1;
            }
        }
        return minIndex;
    }

    public static void main(String[] args) {
        Scanner sc;
        int[] nums;
        try {
            sc = new Scanner(System.in);
            System.out.println("Enter length of nums array :");
            int length = sc.nextInt();
            nums = new int[length];
            for (int i = 0; i < length; i++)
                nums[i] = sc.nextInt();
            Function<int[], Integer> function = new MinimumAverageDifference()::minimumAverageDifference;
            System.out.println(function.apply(nums));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
