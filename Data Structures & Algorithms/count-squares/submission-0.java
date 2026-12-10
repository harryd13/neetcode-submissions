class CountSquares {
    Map<List<Integer>, Integer> freq = new HashMap<>();
    public CountSquares() {
        
    }
    
    public void add(int[] point) {
        List<Integer> key = List.of(point[0], point[1]);
        freq.put(key, freq.getOrDefault(key, 0) + 1);
    }
    
    public int count(int[] point) {
        int x1 = point[0];
        int y1 = point[1];
        int ans = 0;
        for (List<Integer> p : freq.keySet()) {
            int x2 = p.get(0);
            int y2 = p.get(1);

            // Skip invalid diagonals
            if (x1 == x2 ||
                Math.abs(x2 - x1) != Math.abs(y2 - y1)) {
                continue;
            }

            // Get frequencies of all three corners
            int f1 = freq.getOrDefault(List.of(x1, y2), 0);
            int f2 = freq.getOrDefault(List.of(x2, y1), 0);
            int f3 = freq.get(p);

            ans += f1 * f2 * f3;
        }
        return ans;
    }
}
