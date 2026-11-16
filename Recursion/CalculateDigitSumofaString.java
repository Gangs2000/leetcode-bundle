import java.util.Scanner;
import java.util.function.BiFunction;

public class CalculateDigitSumofaString {
    public String digitSum(String s, int k) {
        while (s.length() > k)
            // Keep iterating until S size is lower than oe equal to k
            s = this.getNewString(s, k);
        return s;
    }

    private String getNewString(String s, int k) {
        StringBuilder builder = new StringBuilder();
        int index = 0;
        while (index < s.length()) {
            String subStr = null;
            if (index + k <= s.length()) {
                subStr = s.substring(index, index + k);
            } else
                subStr = s.substring(index);
            builder.append((subStr.length() > 1) ? this.sumOfDigits(subStr) : subStr);
            index = index + k;
        }
        return builder.toString();
    }

    private String sumOfDigits(String s) {
        long sum = 0;
        for (int i = 0; i < s.length(); i++)
            sum += s.charAt(i) - '0';
        return String.valueOf(sum);
    }

    public static void main(String[] args) {
        Scanner sc;
        try {
            sc = new Scanner(System.in);
            System.out.println("Enter String s and k values : ");
            String s = sc.next();
            int k = sc.nextInt();
            BiFunction<String, Integer, String> function = new CalculateDigitSumofaString()::digitSum;
            System.out.println(function.apply(s, k));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
