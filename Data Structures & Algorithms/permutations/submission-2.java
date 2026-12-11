class Solution {
    public List<List<Integer>> permute(int[] nums) {
       List<List<Integer>> res = new ArrayList<>();
       backtrack(nums,0,res); 
       return res;
    }

    private void backtrack(int[] nums,int si,List<List<Integer>> res){
        if(si==nums.length-1){
            res.add(Arrays.stream(nums).boxed().toList());
        }

        Set<Integer> seen = new HashSet<Integer>();
        for(int i=si;i<nums.length;i++){
            if(!seen.contains(nums[i])){
               seen.add(nums[i]);
               swap(nums,si,i);
               backtrack(nums,si+1,res);
               swap(nums,si,i);
            }
        }
    }

    private void swap(int[] nums,int i,int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
