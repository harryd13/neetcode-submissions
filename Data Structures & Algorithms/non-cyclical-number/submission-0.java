class Solution {
    public boolean isHappy(int n) {
        Set<Integer> visited = new HashSet<>();
        while(n!=1){
            //check if visited
            if(visited.contains(n)){
                return false;
            }
            visited.add(n);
            n = getNew(n);
        }
        return true;
    }

    public int getNew(int n){
        int sum = 0;
        while(n>0){
            int d = n%10;
            sum += d*d;
            n/=10;
        }
        return sum;
    }
}
