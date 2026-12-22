import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.BiFunction;

public class MinimumDeletionsforAtMostKDistinctCharacters {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> mapper = new HashMap<>();
        for (char ch : s.toCharArray()) {
            mapper.putIfAbsent(ch, 0);
            mapper.put(ch, mapper.get(ch) + 1);
        }
        if (k > mapper.size())
            return 0;
        return mapper.values().stream().sorted().limit(mapper.size() - k).sorted().reduce(0, (a, b) -> a + b);
    }

    public static void main(String[] args) {
        Scanner sc;
        try {
            sc = new Scanner(System.in);
            System.out.println("Enter a String and K value : ");
            String s = sc.nextLine();
            int k = sc.nextInt();
            BiFunction<String, Integer, Integer> biFunction = new MinimumDeletionsforAtMostKDistinctCharacters()::minDeletion;
            System.out.println(biFunction.apply(s, k));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
