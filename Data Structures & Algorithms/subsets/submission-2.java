class Solution {
    /*
    **************Recursive Approach, I could think of ***************
    public List<List<Integer>> subsets(int[] nums) {
        return helper(nums,0);
    }

    private List<List<Integer>> helper(int[] nums,int index){
        if(index==nums.length){
            List<Integer> emptyList = new ArrayList<>();
            List<List<Integer>> res = new ArrayList<>();
            res.add(emptyList);
            return res;
        }
        
        List<List<Integer>> temp = helper(nums,index+1);
        List<List<Integer>> res = new ArrayList<>();
        for(List<Integer> eleList : temp){
            res.add(eleList);
            List<Integer> appendedList = new ArrayList<>();
            appendedList.add(nums[index]);
            for(Integer ele : eleList){
              appendedList.add(ele);
            }
            res.add(appendedList);
        }

        return res;
    }
    */

    public List<List<Integer>> subsets(int[] nums) {
      List<List<Integer>> res = new ArrayList<>();
      backtrack(nums,0,new ArrayList<>(),res); 
      return res; 
    }

    private void backtrack(int[] nums,int start,List<Integer> path,
    List<List<Integer>> res){
        res.add(new ArrayList<>(path));
        for(int i=start;i<nums.length;i++){
            path.add(nums[i]);
            backtrack(nums,i+1,path,res);
            path.remove(path.size()-1);
        }
    }
    
}
