class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for(char t: tasks){
            freq[t -'A']++;
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(
            (a,b)->{return Integer.compare(b,a);}
        );

        //fill maxheap  
        for(int f: freq){
            if(f>0){
                maxHeap.offer(f);
            }
        }

        Queue<int []> q = new ArrayDeque<>();
        int time = 0; // answer

        while (!maxHeap.isEmpty() || !q.isEmpty()){
            time++;

            //execute most freq task
            if (!maxHeap.isEmpty()) {
                int current = maxHeap.poll(); //used
                if(current-1 > 0){
                    int[] qEntry = new int[] {current-1, time+n};
                    q.offer(qEntry);
                }
            } else {
                // Jump directly to earliest cooldown end
                time = q.peek()[1];
            }  
            //free up any task thats available now
             if (!q.isEmpty() && q.peek()[1] == time) {
                maxHeap.offer(q.poll()[0]);
            } 

        }

        return time;

    }
}
