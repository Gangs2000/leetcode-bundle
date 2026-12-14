import java.util.Arrays;
import java.util.Scanner;
import java.util.function.Function;

public class MaximumProductofThreeElementsAfterOneReplacement {
    public long maxProduct(int[] nums) {
        // Sort the array
        Arrays.sort(nums);
        long maxResult = 0l;
        long[] arr = new long[3];
        for (int i = 0; i < nums.length - 2; i++) {
            maxResult = Math.max(maxResult, this.performArrOp(nums[0], nums[1], nums[nums.length - i - 1], arr));
            maxResult = Math.max(maxResult,
                    this.performArrOp(nums[nums.length - 2], nums[nums.length - 1], nums[i], arr));
        }
        return maxResult;
    }

    private long performArrOp(long element1, long element2, long element3, long[] arr) {
        arr[0] = Math.abs(element1);
        arr[1] = Math.abs(element2);
        arr[2] = Math.abs(element3);
        long minElement = Math.min(arr[0], Math.min(arr[1], arr[2])), exactPower = Math.powExact(10, 5);
        if (arr[0] == minElement)
            return exactPower * arr[1] * arr[2];
        if (arr[1] == minElement)
            return exactPower * arr[0] * arr[2];
        else
            return exactPower * arr[0] * arr[1];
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
            Function<int[], Long> function = new MaximumProductofThreeElementsAfterOneReplacement()::maxProduct;
            System.out.println(function.apply(nums));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
