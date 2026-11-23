import java.util.Scanner;
import java.util.function.Function;

public class CheckifAllAAppearsBeforeAllB {
    public boolean checkString(String s) {
        boolean foundB = false;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'b' && !foundB)
                foundB = true;
            else if (s.charAt(i) == 'a' && foundB)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc;
        try {
            sc = new Scanner(System.in);
            System.out.println("Enter a String : ");
            String str = sc.nextLine();
            Function<String, Boolean> function = new CheckifAllAAppearsBeforeAllB()::checkString;
            System.out.println(function.apply(str));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
