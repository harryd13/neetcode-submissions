class Solution {
    public double myPow(double x, int n) {
        long power = n;
        if(power<0){
            return 1/solve(x,-power);
        }
        else{
            return solve(x,power);
        }
    }
    public double solve(double x, long n){
        //base 
        if(n == 0)return 1;
        //solve smaller problem
        double half = solve(x,n/2);
        //even power
        if(n%2 == 0){
            return half*half;
        }
        else{
            return x*half*half;
        }
    }
}
