import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];
        for (int u : outDegree.keySet()) {
            int out = outDegree.getOrDefault(u, 0);
            int in = inDegree.getOrDefault(u, 0);
            if (out - in == 1) {
                start = u;
                break;
            }
        }

        List<int[]> resultList = new ArrayList<>(pairs.length);
        dfs(start, adj, resultList);
        Collections.reverse(resultList);

        return resultList.toArray(new int[pairs.length][2]);
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> adj, List<int[]> resultList) {
        Deque<Integer> neighbors = adj.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.pollFirst();
            dfs(v, adj, resultList);
            resultList.add(new int[]{u, v});
        }
    }
}