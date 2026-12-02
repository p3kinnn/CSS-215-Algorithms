class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<int[]>[] graph = new ArrayList[n+1];
        for (int i = 0; i <=n; i++) {
            graph[i] = new ArrayList<>();

        }
        for (int[] t: times) {
            graph[t[0]].add(new int[]{t[1], t[2]});
        }
        int[] dist = new int[n+1];
        boolean[] visited = new boolean[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        PriorityQueue<int[]>priorityQueue = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        priorityQueue.add(new int[]{k, 0});
        while (!priorityQueue.isEmpty()) {
            int[] current = priorityQueue.poll();
            int node = current[0];
            if (!visited[node]) {
                visited[node] = true;
                for (int[] edge: graph[node]) {
                    int v = edge[0];
                    int w = edge[1];
                    int newDist = dist[node] + w;
                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        priorityQueue.add(new int[]{v, newDist});
                    }
                }
            }
        }
        int max = 0;
        for (int i = 1; i <=n;i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }
            if (dist[i] > max) {
                max = dist[i];
            }
        } 
        return max;   
    }
}