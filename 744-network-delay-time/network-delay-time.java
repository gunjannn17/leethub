
import java.util.*;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        // 1. Create adjacency list
        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        // 2. Store all directed edges
        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            adj.get(u).add(new int[]{v, w});
        }

        // 3. Initialize distance array
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        // Starting node has distance 0
        dist[k] = 0;

        // 4. Create min PriorityQueue
        // Each entry: {node, distance}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );

        pq.offer(new int[]{k, 0});

        // 5. Apply Dijkstra's algorithm
        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int node = current[0];
            int distance = current[1];

            // Skip outdated entries
            if (distance > dist[node]) {
                continue;
            }

            // Visit all neighbouring nodes
            for (int[] neighbour : adj.get(node)) {

                int nextNode = neighbour[0];
                int weight = neighbour[1];

                // Calculate new possible distance
                int newDistance = distance + weight;

                // Update if shorter path is found
                if (newDistance < dist[nextNode]) {

                    dist[nextNode] = newDistance;

                    pq.offer(new int[]{nextNode, newDistance});
                }
            }
        }

        // 6. Find maximum shortest distance
        int answer = 0;

        for (int i = 1; i <= n; i++) {

            // If any node is unreachable
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }

            answer = Math.max(answer, dist[i]);
        }

        return answer;
    }
}
