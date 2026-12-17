import java.util.Scanner;
import java.util.function.Function;

public class MinimumNumberofFoodBucketstoFeedtheHamsters {
    public int minimumBuckets(String hamsters) {
        if (!hamsters.contains("H"))
            return 0;
        if (!hamsters.contains(".") && hamsters.contains("H"))
            return -1;
        if (hamsters.contains("HHH") || hamsters.subSequence(0, 2).equals("HH")
                || hamsters.substring(hamsters.length() - 2).equals("HH"))
            return -1;
        if (hamsters.length() < 3 && hamsters.contains(".") && hamsters.contains("H"))
            return 1;
        int totalBuckets = 0;
        if (hamsters.length() > 2) {
            int index = 0;
            while (index < hamsters.length()) {
                if (index + 2 < hamsters.length() && hamsters.substring(index, index + 3).equals("H.H")) {
                    totalBuckets++;
                    index += 3;
                } else {
                    if (hamsters.charAt(index) == 'H')
                        totalBuckets++;
                    index++;
                }
            }
        }
        return totalBuckets;
    }

    public static void main(String[] args) {
        Scanner sc;
        try {
            sc = new Scanner(System.in);
            System.out.println("Enter a String :");
            String hamsters = sc.nextLine();
            Function<String, Integer> function = new MinimumNumberofFoodBucketstoFeedtheHamsters()::minimumBuckets;
            System.out.println(function.apply(hamsters));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
