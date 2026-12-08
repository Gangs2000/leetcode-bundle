import java.util.Scanner;
import java.util.function.Function;

public class FirstMatchingCharacterFromBothEnds {
    public int firstMatchingIndex(String s) {
        int index = 0;
        while (index < s.length() / 2) {
            if (s.charAt(index) == s.charAt(s.length() - index - 1))
                return index;
            index++;
        }
        return (s.length() % 2 == 1) ? s.length() / 2 : -1;
    }

    public static void main(String[] args) {
        Scanner sc;
        try {
            sc = new Scanner(System.in);
            System.out.println("Enter String value : ");
            String s = sc.next();
            Function<String, Integer> function = new FirstMatchingCharacterFromBothEnds()::firstMatchingIndex;
            System.out.println(function.apply(s));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
