import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class MatchSubstringAfterReplacement {
    Map<Character, Set<Character>> mapper;

    public MatchSubstringAfterReplacement() {
        mapper = new HashMap<>();
    }

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // Map old char to new char
        this.mapOldToNewChars(mappings);
        if (s.equals(sub) && mapper.isEmpty())
            return true;
        for (int i = 0; i < s.length(); i++) {
            char originalChar = s.charAt(i), subStrChar = sub.charAt(0);
            // First char match
            if ((i + 1) < s.length() && this.charMatchValidation(originalChar, subStrChar)
                    && this.findMatchingSubStr(s, sub, i + 1))
                return true;
        }
        return false;
    }

    private void mapOldToNewChars(char[][] mappings) {
        for (char[] chars : mappings) {
            mapper.putIfAbsent(chars[0], new HashSet<>());
            mapper.computeIfPresent(chars[0], (k, v) -> mapper.get(k)).add(chars[1]);
        }
    }

    private boolean findMatchingSubStr(String s, String sub, int currentIndex) {
        for (int i = 1; i < sub.length(); i++) {
            char originalChar = s.charAt(currentIndex), subStrChar = sub.charAt(i);
            if (!this.charMatchValidation(originalChar, subStrChar))
                return false;
            currentIndex++;
        }
        return true;
    }

    private boolean charMatchValidation(char original, char subStr) {
        if (original == subStr || (mapper.containsKey(subStr) && mapper.get(subStr).contains(original)))
            return true;
        return false;
    }

    public static void main(String[] args) {
        Scanner sc;
        char[][] mappings;
        try {
            sc = new Scanner(System.in);
            System.out.println("Enter S and Sub string values : ");
            String s = sc.nextLine(), sub = sc.nextLine();
            System.out.println("Enter length of char mappings array : ");
            int length = sc.nextInt();
            mappings = new char[length][2];
            for (int i = 0; i < length; i++) {
                mappings[i][0] = sc.next().charAt(0);
                mappings[i][1] = sc.next().charAt(0);
            }
            System.out.println(new MatchSubstringAfterReplacement().matchReplacement(s, sub, mappings));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
