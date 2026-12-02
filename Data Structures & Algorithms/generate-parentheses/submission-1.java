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
        if (a > 0) {
    temp += '(';
    solve(a - 1, b, temp);

    // Backtrack
    temp = temp.substring(0, temp.length() - 1);
}

if (b > a) {
    temp += ')';
    solve(a, b - 1, temp);

    // Backtrack
    temp = temp.substring(0, temp.length() - 1);
}
    }
}
