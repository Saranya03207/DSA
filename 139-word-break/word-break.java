class Solution {
    int[] dp;
    public boolean solve(String s, List<String> wordDict, int i){
        if(i == s.length()){
            return true;
        }
        if(dp[i] != -1){
            return dp[i] == 1;
        }
        for(String varthai : wordDict){
            if(s.startsWith(varthai, i)){
                if(solve(s, wordDict, i + varthai.length())){
                    dp[i] = 1;
                    return true;
                }
            }
        }
        dp[i] = 0;
        return false;
    }
    public boolean wordBreak(String s, List<String> wordDict) {
        
        dp = new int[s.length()];
        Arrays.fill(dp, -1);
        return solve(s, wordDict, 0);
    }
}