class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] arr = new int[128];
        int cnt = 0;
        int i = 0;
        int maxC = 0;
        for(int j = 0; j < s.length(); j++){
            arr[s.charAt(j)]++;
            while(arr[s.charAt(j)]>1){
                arr[s.charAt(i)]--;
                i++;
                cnt--;
            }
            cnt++;
            maxC = Math.max(maxC,cnt);
        }
        return maxC;
    }
}