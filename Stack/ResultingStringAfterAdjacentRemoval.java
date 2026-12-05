import java.util.Scanner;
import java.util.function.UnaryOperator;

public class ResultingStringAfterAdjacentRemoval {

    public String resultingString(String s) {
        boolean isCharRemoved = false;
        StringBuilder builder = new StringBuilder();
        for (char character : s.toCharArray()) {
            if (!builder.isEmpty()) {
                char lastChar = builder.charAt(builder.length() - 1);
                byte peekChar = (byte) lastChar, currentChar = (byte) character;
                boolean specialCondition = (lastChar == 'a' && character == 'z')
                        || (lastChar == 'z' && character == 'a');
                if ((Math.abs(peekChar - currentChar) == 1) || specialCondition) {
                    builder.deleteCharAt(builder.length() - 1);
                    isCharRemoved = true;
                }
            }
            if (!isCharRemoved)
                builder.append(character);
            isCharRemoved = false;
        }
        return builder.toString();
    }

    public static void main(String[] args) {
        Scanner sc;
        try {
            sc = new Scanner(System.in);
            System.out.println("Enter a String :");
            String str = sc.next();
            UnaryOperator<String> operator = new ResultingStringAfterAdjacentRemoval()::resultingString;
            System.out.println(operator.apply(str));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
