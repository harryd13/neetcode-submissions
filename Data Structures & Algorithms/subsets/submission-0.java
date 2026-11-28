class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        // [1,2,3] - [[][1][2][3]...[1,2,3]]   
        solve(nums, 0, new ArrayList<>());
        return ans;
    }
    public void solve(int[] nums, int i, List<Integer> temp){
        if(i == nums.length){
            ans.add(temp);
            return;
        }
        //take
        List<Integer> tlist = new ArrayList<>(temp);
        tlist.add(nums[i]);
        solve(nums, i+1,tlist);

        //not take
        List<Integer> nlist = new ArrayList<>(temp);
        solve(nums, i+1,nlist);
    }
}
