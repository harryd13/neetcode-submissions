class Solution {
    List<String> ans = new ArrayList<>();
    String[] map = {
            "",     // 0
            "",     // 1
            "abc",  // 2
            "def",  // 3
            "ghi",  // 4
            "jkl",  // 5
            "mno",  // 6
            "pqrs", // 7
            "tuv",  // 8
            "wxyz"  // 9
        };
    public List<String> letterCombinations(String digits) {
        if (digits.isEmpty()) return ans;
        solve(digits, 0, "");
        return ans;
    }
    public void solve(String digits, int i, String temp){
        //base
        if(i == digits.length()){
            ans.add(temp);
            return;
        }

        String letters = map[digits.charAt(i) - '0'];
        for (char c : letters.toCharArray()){
            //take
            solve(digits, i+1, temp+c);

        }
    }
}
