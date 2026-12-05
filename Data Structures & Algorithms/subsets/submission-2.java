class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        //[1,2,3] -> [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
        solve(nums, 0, new ArrayList<>());
        return ans;
    }
    public void solve(int[] nums, int index,List<Integer> temp){
        //base condn
        if(index == nums.length){
            ans.add(temp);
            return;
        }
        //take
        List<Integer> tlist = new ArrayList<>(temp);
        tlist.add(nums[index]);
        solve(nums, index+1, tlist);
        //not take
        List<Integer> nlist = new ArrayList<>(temp);
        solve(nums, index+1, nlist);
    }
}
