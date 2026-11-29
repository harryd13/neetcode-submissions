class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        solve(nums, 0, target , new ArrayList<>());
        return ans;
    }
    public void solve(int[] nums, int i, int target, List<Integer> temp){
        if(target == 0){
            ans.add(new ArrayList(temp));
            return;
        }
        if (i == nums.length || target < 0) {
            return;
        }
        //take
        temp.add(nums[i]);
        solve(nums, i,target-nums[i], temp);
        //not take
        temp.remove(temp.size()-1);
        solve(nums, i+1,target, temp);
    }
}
