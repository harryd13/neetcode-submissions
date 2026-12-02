class Solution {
    List<String> ans = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        solve(n,n,"");
        return ans;
    }
    public void solve(int a, int b, String temp){
        //base 
        if(a == 0 && b==0){
            ans.add(temp);
            return;
        }
        // add (
        if(a>0){
            solve(a-1,b, temp+'(');
        }
        if(b>a){
            solve(a,b-1,temp+')');
        }
    }
}
