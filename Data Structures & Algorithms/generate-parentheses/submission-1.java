class Solution {
    /*
    public List<String> generateParenthesis(int n) {
        List<String>[] dp = new List[n+1];
        dp[0] = Arrays.asList("");
        dp[1] = Arrays.asList("()");

        for(int i=2;i<=n;i++){
            dp[i] = new ArrayList<>();
            int inner = i-1;
            int outer = 0;

            while(inner>=0 && outer<=i-1){
                for(String in : dp[inner]){
                    for(String out : dp[outer]){
                        StringBuilder sb = new StringBuilder();
                        sb.append("(");
                        sb.append(in);
                        sb.append(")");
                        sb.append(out);
                        dp[i].add(sb.toString());
                    }
                }
                inner--;
                outer++;
            }
        }

        return dp[n];
    }
    */

    /*
      The backtracking version (since you said you're thinking about it)

Build the string left to right and keep two counters. The two rules are the whole algorithm:

You can add ( if you've used fewer than n of them.
You can add ) only if there are more ( than ) so far.
    
    */
    

     public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        backtrack(n,0,0,new StringBuilder(),res);
        return res;
     }

     private void backtrack(int n,int open,int close,StringBuilder sb,List<String> res){
        if(sb.length()==2*n){
            res.add(sb.toString());
            return;
        }

        if(open<n){
            sb.append('(');
            backtrack(n,open+1,close,sb,res);
            sb.deleteCharAt(sb.length() - 1);
        }

        if(close<open){
            sb.append(')');
            backtrack(n,open,close+1,sb,res);
            sb.deleteCharAt(sb.length() - 1);
        }
     }

}
