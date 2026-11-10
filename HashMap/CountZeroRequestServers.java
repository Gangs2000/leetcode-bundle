import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class CountZeroRequestServers {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        int[] resultArr = new int[queries.length];
        Map<Integer, Set<Integer>> timeMapper = new HashMap<>();
        this.prepareTimeMapper(logs, timeMapper);
        int[][] timedQuery = this.prepareQueriesByTimeOrder(queries, x);
        int[] servers = new int[n + 1];
        int activeServers = 0, currentLow = timedQuery[0][0], currentHigh = currentLow - 1;
        for (int i = 0; i < timedQuery.length; i++) {
            int low = timedQuery[i][0], high = timedQuery[i][1];
            for (int t = currentHigh + 1; t <= high; t++) {
                Set<Integer> uniqueServers = timeMapper.get(t);
                if (uniqueServers == null)
                    continue;
                for (int server : uniqueServers) {
                    if (servers[server]++ == 0)
                        activeServers++;
                }
            }
            currentHigh = Math.max(high, currentHigh);

            for (int t = currentLow; t < low; t++) {
                Set<Integer> uniqueServers = timeMapper.get(t);
                if (uniqueServers == null)
                    continue;
                for (int server : uniqueServers) {
                    if (--servers[server] == 0)
                        activeServers--;
                }
            }
            currentLow = Math.max(low, currentLow);
            resultArr[timedQuery[i][2]] = n - activeServers;
        }

        return resultArr;
    }

    private void prepareTimeMapper(int[][] logs, Map<Integer, Set<Integer>> timeMapper) {
        // Key -> Time, Value -> ServerIds
        for (int i = 0; i < logs.length; i++) {
            Set<Integer> serverIds = null;
            if (timeMapper.containsKey(logs[i][1])) {
                serverIds = timeMapper.get(logs[i][1]);
                serverIds.add(logs[i][0]);
            } else {
                serverIds = new HashSet<>();
                serverIds.add(logs[i][0]);
            }
            timeMapper.put(logs[i][1], serverIds);
        }
    }

    private int[][] prepareQueriesByTimeOrder(int[] queries, int x) {
        Comparator<int[]> comparator = new Comparator<int[]>() {
            @Override
            public int compare(int[] arg0, int[] arg1) {
                if (arg0[0] == arg1[0])
                    return Integer.valueOf(arg0[1]).compareTo(arg1[1]);
                return Integer.valueOf(arg0[0]).compareTo(arg1[0]);
            }
        };
        int[][] timeOrderForQuery = new int[queries.length][3];
        for (int i = 0; i < queries.length; i++) {
            timeOrderForQuery[i][0] = queries[i] - x;
            timeOrderForQuery[i][1] = queries[i];
            timeOrderForQuery[i][2] = i; // Store original index
        }
        Arrays.sort(timeOrderForQuery, comparator);
        return timeOrderForQuery;
    }

    public static void main(String[] args) {
        int[][] logs;
        int[] queries;
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter length of N, X : ");
            int n = sc.nextInt(), x = sc.nextInt();
            System.out.println("Enter log arr size : ");
            int logArrLen = sc.nextInt();
            logs = new int[logArrLen][2];
            for (int i = 0; i < logArrLen; i++) {
                logs[i][0] = sc.nextInt();
                logs[i][1] = sc.nextInt();
            }
            System.out.println("Enter queries arr size : ");
            int queryArrLen = sc.nextInt();
            queries = new int[queryArrLen];
            for (int i = 0; i < queryArrLen; i++)
                queries[i] = sc.nextInt();
            System.out.println(new CountZeroRequestServers().countServers(n, logs, x, queries));
            sc.close();
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
