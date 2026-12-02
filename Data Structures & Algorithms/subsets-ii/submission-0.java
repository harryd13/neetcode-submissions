class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        solve(nums, 0, new ArrayList<>());
        return ans;
    }
    public void solve(int[] nums, int i, List<Integer> temp){
        //base
        if(i==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        //take
        temp.add(nums[i]);
        solve(nums, i+1, temp);

        temp.remove(temp.size()-1);
        //not take
        while(i + 1 < nums.length && nums[i]==nums[i+1]){
            i++;
        }
        solve(nums, i+1, temp);
    }
}
