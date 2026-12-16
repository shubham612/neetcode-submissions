class Solution {
    public List<String> letterCombinations(String digits) {
        if(digits.length()<=0){
            return new ArrayList<>();
        }
        Map<Integer,String> map = new HashMap<>();
        List<String> res = new ArrayList<>();
        getNumberLetterMap(map);
        backtrack(digits,new StringBuilder(),res,map);
        return res;
    }

    private void backtrack(String digits,StringBuilder sb,List<String> res,Map<Integer,String> map){
        if(digits.length()<=0){
            res.add(sb.toString());
            return;
        }

        int num =  Integer.parseInt(digits.substring(0,1));
        String str = map.get(num);
        if(str!=null && !str.isEmpty()){
            for(int i=0;i<str.length();i++){
            sb.append(str.charAt(i));
            backtrack(digits.substring(1),sb,res,map);
            sb.deleteCharAt(sb.length() - 1);
          }
        }
       
    }

    private void getNumberLetterMap(Map<Integer,String> map){
             map.put(2,"abc");
             map.put(3,"def");
             map.put(4,"ghi");
             map.put(5,"jkl");
             map.put(6,"mno");
             map.put(7,"pqrs");
             map.put(8,"tuv");
             map.put(9,"wxyz");        
    }
}
