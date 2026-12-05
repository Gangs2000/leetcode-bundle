import java.util.Scanner;
import java.util.Stack;
import java.util.function.UnaryOperator;

public class ResultingStringAfterAdjacentRemoval {
    Stack<Character> stack;

    public ResultingStringAfterAdjacentRemoval() {
        stack = new Stack<>();
    }

    public String resultingString(String s) {
        boolean isCharRemoved = false;
        for (char character : s.toCharArray()) {
            if (!stack.isEmpty()) {
                byte peekChar = (byte) stack.peek().charValue(), currentChar = (byte) character;
                boolean specialCondition = (stack.peek() == 'a' && character == 'z')
                        || (stack.peek() == 'z' && character == 'a');
                if ((Math.abs(peekChar - currentChar) == 1) || specialCondition) {
                    stack.pop();
                    isCharRemoved = true;
                }
            }
            if (!isCharRemoved)
                stack.push(character);
            isCharRemoved = false;
        }
        return this.prepareResultStr(stack);
    }

    private String prepareResultStr(Stack<Character> stack) {
        StringBuilder builder = new StringBuilder();
        while (!stack.isEmpty())
            builder.append(stack.pop());
        return builder.reverse().toString();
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
