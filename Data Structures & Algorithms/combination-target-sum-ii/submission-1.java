class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        helper(candidates,0,new ArrayList<>(),target,res);
        return res;
    }

    private void helper(int[] nums,int si,List<Integer> path,int remaining,List<List<Integer>> res){
        if(remaining>=0){
            if(remaining==0){
                res.add(new ArrayList<>(path));
            }

            for(int i=si;i<nums.length && nums[i]<=remaining;i++){
                if(i>si && nums[i]==nums[i-1]){ // To avoid duplicate
                    continue;
                }
                path.add(nums[i]);
                helper(nums,i+1,path,remaining-nums[i],res); // i+1 to no consider same element again for combinations like we did in previous problem, where we're passing i again so that same element can be included multiple times in combination to reach the required.
                path.remove(path.size()-1);
            }
        }
    }
}
