class Solution {
    public int[][] kClosest(int[][] points, int k) {
        // [[0,2],[2,2]]
        // we need pq to store arrays
        PriorityQueue<int []> pq = new PriorityQueue<>(
            (a,b) -> {
                int distA = a[0]*a[0] + a[1]*a[1];
                int distB = b[0]*b[0] + b[1]*b[1];
                return Integer.compare(distB,distA);
            }
        );
        // now we fill our pq
        for(int[] point: points){
            pq.offer(point);
            if(pq.size()>k)pq.poll();
        }

        // we wanna return int[][]
        int [][] ans = new int[k][2];
        int i = 0;
        while (pq.size()>0){
            ans[i] = pq.peek();
            pq.poll();
            i++;
        }
        return ans;

    }
}
