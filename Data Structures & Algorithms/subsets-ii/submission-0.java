class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums,0,new ArrayList<>(),res);
        return res;
    }

    private void backtrack(int[] nums,int si,List<Integer> path,
    List<List<Integer>> res){
        res.add(new ArrayList<>(path));
        for(int i=si;i<nums.length;i++){
            if(i>si && nums[i]==nums[i-1]){
                continue;
            }
            path.add(nums[i]);
            backtrack(nums,i+1,path,res);
            path.remove(path.size()-1);
        }
    }
}
