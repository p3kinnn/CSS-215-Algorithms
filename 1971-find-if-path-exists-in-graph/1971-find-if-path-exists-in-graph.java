class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        int[] parent = new int[n];
        for (int i = 0; i < parent.length; i++) {
            parent[i] = i;
        }
        for (int j = 0; j < edges.length; j++) {
            int a = edges[j][0];
            int b = edges[j][1];
            int rootA = find(parent, a);
            int rootB = find(parent, b);

            parent[rootA] = rootB;
        }
        int first = find(parent, source);
        int second = find(parent, destination);
        return first == second;
    }
    static int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}