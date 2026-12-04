class Solution {
    List<List<String>> ans = new ArrayList<>();
    public List<List<String>> partition(String s) {
        solve(s, 0, new ArrayList<>());
        return ans;
    }

    public void solve(String s, int i, List<String> temp){
        if (i == s.length()) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        //run loop for all possible endings of first string
         for (int j = i; j < s.length(); j++) {
            if (!isPalindrome(s, i, j)) continue;
            // Pick
            temp.add(s.substring(i, j + 1));
            // Solve remaining string
            solve(s, j + 1, temp);
            // Backtrack
            temp.remove(temp.size() - 1);
        }
    }
    public boolean isPalindrome(String s, int left, int right) {

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
