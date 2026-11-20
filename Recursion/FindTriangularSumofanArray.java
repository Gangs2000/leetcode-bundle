import java.util.Scanner;
import java.util.function.Function;

public class FindTriangularSumofanArray {
    public int triangularSum(int[] nums) {
        int round = 1;
        while ((round - 1) != nums.length) {
            for (int i = 0; i < nums.length - round; i++)
                nums[i] = ((nums[i] + nums[i + 1]) % 10);
            round++;
        }
        return nums[0];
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
            Function<int[], Integer> function = new FindTriangularSumofanArray()::triangularSum;
            System.out.println(function.apply(nums));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
