import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.function.UnaryOperator;

public class ToggleLightBulbs {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Integer> mapper = new TreeMap<>();
        for (int number : bulbs) {
            mapper.putIfAbsent(number, 0);
            mapper.put(number, mapper.get(number) + 1);
        }
        return mapper.entrySet().stream().filter(entry -> entry.getValue() % 2 == 1).map(Map.Entry::getKey).toList();
    }

    public static void main(String[] args) {
        Scanner sc;
        List<Integer> list = new LinkedList<>();
        try {
            sc = new Scanner(System.in);
            System.out.println("Enter length of bulbs list : ");
            int length = sc.nextInt();
            for (int i = 0; i < length; i++)
                list.add(sc.nextInt());
            UnaryOperator<List<Integer>> unaryOperator = new ToggleLightBulbs()::toggleLightBulbs;
            System.out.println(unaryOperator.apply(null));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
