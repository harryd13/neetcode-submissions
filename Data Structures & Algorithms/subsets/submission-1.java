class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        // [1,2,3] - [[][1][2][3]...[1,2,3]]   
        solve(nums, 0, new ArrayList<>());
        return ans;
    }
    public void solve(int[] nums, int i, List<Integer> temp){
        if(i == nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        //take;
        temp.add(nums[i]); // [1]
        solve(nums, i+1,temp);
        temp.remove(temp.size() - 1);
        //not take
        solve(nums, i+1,temp);
    }
}
