class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        backtrack(s,new ArrayList<>(),res);
        return res;
    }

    private void backtrack(String s,List<String> path,List<List<String>> res){
        if(s.length()==0){
            res.add(new ArrayList<>(path));
        }

        for(int i=0;i<s.length();i++){
            String partition = s.substring(0,i+1);
            String remain = s.substring(i+1);
            if(isPalindrome(partition)){
                path.add(partition);
                backtrack(remain,path,res);
                path.remove(path.size()-1);
            }
        }
    }

    private boolean isPalindrome(String str){
        int i=0;
        int j = str.length()-1;
        while(i<=j){
           if(str.charAt(i)!=str.charAt(j)){
             return false;
           }
           i++;
           j--;
        }
        return true;
    }
}
