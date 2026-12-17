import java.util.Scanner;
import java.util.function.UnaryOperator;

public class ReplaceAllDigitswithCharacters {
    public String replaceDigits(String s) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0)
                builder.append(s.charAt(i));
            else {
                char newChar = (char) ((s.charAt(i) - '0') + (byte) s.charAt(i - 1));
                builder.append(newChar);
            }
        }
        return builder.toString();
    }

    public static void main(String[] args) {
        Scanner sc;
        try {
            sc = new Scanner(System.in);
            System.out.println("Enter a String : ");
            String str = sc.next();
            UnaryOperator<String> unary = new ReplaceAllDigitswithCharacters()::replaceDigits;
            System.out.println(unary.apply(str));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
