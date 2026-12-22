class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int s: stones){
            pq.offer(s);
        }
        while(pq.size()>1){
            int m = pq.poll();
            int n = pq.poll();
            if(m==n) continue;
            pq.offer(m-n);
        }
        if(pq.size()==0)return 0; 
        return pq.peek();
    }
}
