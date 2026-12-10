class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        helper(nums,0,new ArrayList<>(),res,target);
        return res;
    }

    private void helper(int[] nums,int si,List<Integer> path,List<List<Integer>> res,int target){
        if(target>=0){
            if(target==0){
                res.add(new ArrayList<>(path));
            }

            for(int i=si;i<nums.length;i++){
                path.add(nums[i]);
                helper(nums,i,path,res,target-nums[i]);
                path.remove(path.size()-1);
            }
        }
    }
}
