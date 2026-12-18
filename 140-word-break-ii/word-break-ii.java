class Solution {
    HashMap<Integer, List<String>> dp = new HashMap<>();
    public List<String> solve(String s,  List<String> wordDict, int i){

        if(i == s.length()){
            List<String> base = new ArrayList<>();
            base.add("");
            return base;
        }

        if(dp.containsKey(i)){
            return dp.get(i);
        }

        List<String> ans = new ArrayList<>();
        for(String varthai : wordDict){
            if(s.startsWith(varthai, i)){
                List<String> metham = solve(s, wordDict, i + varthai.length());
                for(String adutha_Varthai : metham){
                    if(adutha_Varthai.isEmpty()){
                        ans.add(varthai);
                    }else{
                        ans.add(varthai + " " + adutha_Varthai);
                    }
                }
            }
        }
        dp.put(i,ans);
        return ans;
    }
    public List<String> wordBreak(String s, List<String> wordDict) {
        return solve(s, wordDict, 0);
    }
}