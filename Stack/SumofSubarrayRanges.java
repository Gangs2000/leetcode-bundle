import java.util.Scanner;
import java.util.Stack;
import java.util.function.Function;

public class SumofSubarrayRanges {
    public long subArrayRanges(int[] nums) {
        Stack<Integer> stack = new Stack<>();
        long totalSubArrCount = 0;
        for (int i = 0; i <= nums.length; i++) {
            while (!stack.isEmpty() && (i == nums.length || nums[i] <= nums[stack.peek()])) {
                int middle = stack.pop(), left = stack.isEmpty() ? -1 : stack.peek(), right = i;
                long subArrCounts = (right - middle) * (middle - left);
                totalSubArrCount -= (subArrCounts * nums[middle]);
            }
            stack.push(i);
        }
        stack.clear();
        for (int i = 0; i <= nums.length; i++) {
            while (!stack.isEmpty() && (i == nums.length || nums[i] >= nums[stack.peek()])) {
                int middle = stack.pop(), left = stack.isEmpty() ? -1 : stack.peek(), right = i;
                long subArrCounts = (right - middle) * (middle - left);
                totalSubArrCount += (subArrCounts * nums[middle]);
            }
            stack.push(i);
        }
        return totalSubArrCount;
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
            Function<int[], Long> function = new SumofSubarrayRanges()::subArrayRanges;
            System.out.println(function.apply(nums));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
