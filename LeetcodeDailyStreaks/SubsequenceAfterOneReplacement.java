import java.util.Scanner;
import java.util.function.BiFunction;

public class SubsequenceAfterOneReplacement {
    public boolean canMakeSubsequence(String s, String t) {
        if (s.length() > t.length())
            return false;
        int notFoundCount = 0, lastFound = Integer.MAX_VALUE, index = s.length() - 1;
        while (index >= 0) {
            int lastIndex = t.lastIndexOf(s.charAt(index));
            if (lastIndex != -1) {
                if (lastFound - lastIndex == 1 && notFoundCount > 0)
                    return false;
                if (lastIndex > lastFound)
                    return false;
                if (lastIndex == t.length() - 1 && t.substring(0, lastIndex).lastIndexOf(s.charAt(index)) == -1
                        && notFoundCount > 0)
                    return false;
                lastFound = lastIndex;
                t = t.substring(0, lastIndex);
            } else if (lastFound == 0 && s.charAt(index) != s.charAt(index + 1))
                return false;
            else
                notFoundCount++;
            if (notFoundCount > 1)
                return false;
            index--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc;
        try {
            sc = new Scanner(System.in);
            System.out.println("Enter S and T Strings : ");
            String s = sc.nextLine(), t = sc.nextLine();
            BiFunction<String, String, Boolean> biFunction = new SubsequenceAfterOneReplacement()::canMakeSubsequence;
            System.out.println(biFunction.apply(s, t));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }

    }
}
