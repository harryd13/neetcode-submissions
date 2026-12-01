class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> permute(int[] nums) {
        solve(nums, nums.length, new ArrayList<>());
        return ans;
    }

    public void solve(int[] nums, int i, List<Integer> temp) {

        // Base condition
        if (i == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        // Explore all available choices
        for (int j = 0; j < nums.length; j++) {

            if (temp.contains(nums[j])) continue;

            // Pick
            temp.add(nums[j]);

            // Fill remaining i-1 positions
            solve(nums, i - 1, temp);

            // Undo the choice
            temp.remove(temp.size() - 1);
        }
    }
}