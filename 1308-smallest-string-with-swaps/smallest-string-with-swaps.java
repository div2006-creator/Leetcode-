class Solution {
    int[] parent;
    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    void union(int x, int y) {
        int p1 = find(x);
        int p2 = find(y);
        if (p1 != p2) {
            parent[p2] = p1;
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int p = find(i);
            map.putIfAbsent(p, new PriorityQueue<>());
            map.get(p).offer(s.charAt(i));
        }
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int p = find(i);
            ans.append(map.get(p).poll());
        }
        return ans.toString();
    }
}