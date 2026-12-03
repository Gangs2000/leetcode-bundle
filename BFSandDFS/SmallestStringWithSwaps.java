import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.BiFunction;
import java.util.stream.IntStream;

public class SmallestStringWithSwaps {
    int[] parent;
    Map<Integer, List<Integer>> groups;
    Map<Integer, List<Character>> charGroups;

    public SmallestStringWithSwaps() {
        groups = new HashMap<>();
        charGroups = new HashMap<>();
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        parent = new int[s.length()];
        for (int i = 0; i < parent.length; i++)
            parent[i] = i;
        // Update indicies
        this.updateIndicies(pairs);
        // Prepare groups
        this.prepareGroups(s);
        return this.buildFinalString(s);
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path compression
            x = parent[x];
        }
        return x;
    }

    private void updateIndicies(List<List<Integer>> pairs) {
        for (List<Integer> pair : pairs) {
            int rx = find(pair.get(0)), ry = find(pair.get(1));
            if (rx != ry)
                parent[ry] = rx;
        }
    }

    private void prepareGroups(String str) {
        for (int i = 0; i < str.length(); i++) {
            int root = find(i);
            groups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
            charGroups.computeIfAbsent(root, k -> new ArrayList<>()).add(str.charAt(i));
        }
    }

    private String buildFinalString(String str) {
        StringBuilder builder = new StringBuilder(str);
        for (int i = 0; i < str.length(); i++) {
            if (groups.containsKey(i) && charGroups.containsKey(i)) {
                List<Integer> indicies = groups.get(i);
                List<Character> sortedChars = charGroups.get(i);
                Collections.sort(sortedChars);
                IntStream.range(0, indicies.size()).boxed().forEach((index) -> {
                    builder.setCharAt(indicies.get(index), sortedChars.get(index));
                });
            }
        }
        return builder.toString();
    }

    public static void main(String[] args) {
        Scanner sc;
        List<List<Integer>> pairs;
        try {
            sc = new Scanner(System.in);
            System.out.println("Enter String S value : ");
            String s = sc.next();
            System.out.println("Enter length of pairs list : ");
            pairs = new LinkedList<>();
            int length = sc.nextInt();
            for (int i = 0; i < length; i++) {
                int x = sc.nextInt(), y = sc.nextInt();
                pairs.add(Arrays.asList(x, y));
            }
            BiFunction<String, List<List<Integer>>, String> biFunction = new SmallestStringWithSwaps()::smallestStringWithSwaps;
            System.out.println(biFunction.apply(s, pairs));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
