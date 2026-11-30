class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        Arrays.sort(nums);
        solve(nums, 0, target, new ArrayList<>());
        return ans;
    }
    public void solve(int[] nums, int i, int target, List<Integer> temp){
        //base answer
        if(target == 0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(i==nums.length || target < 0){
            return;
        }

        //take
        temp.add(nums[i]);
        solve(nums, i+1, target-nums[i], temp);
        //backtrack
        temp.remove(temp.size()-1);
        //not take
        while (i + 1 < nums.length && nums[i+1] == nums[i]) {
            i++;
        }
        solve(nums, i+1, target, temp);
    }
}
