class Solution {
    public long appealSum(String s) {
        long ans  = 0;
        int[] prev = new int[26];

        Arrays.fill(prev,-1);
        for(int i = 0; i < s.length(); i++){
            int ch = s.charAt(i) - 'a';
            ans += (long)(i - prev[ch]) * (s.length() - i);
            prev[ch] = i;
        }
        return ans;
    }
}