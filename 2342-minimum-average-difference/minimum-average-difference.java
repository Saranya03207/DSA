class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n =nums.length;
        long[] prefix = new long[n+1];
         prefix[0]=0;
        for(int i=1;i<n+1;i++){
            prefix[i]=prefix[i-1]+nums[i-1];
        }
        long minDiff = Integer.MAX_VALUE;
        int idx =0;
        for(int i=0;i<n;i++){
            long sub = prefix[i+1]/(i+1);
            long nume= prefix[n] - prefix[i+1];
            long deno = (n-1==i) ? 0: nume/(n-i-1);
            long ans= Math.abs(sub - deno);
            
            if(ans<minDiff){
                minDiff = ans;
                idx = i;
            }
        }
        return idx;
    }
}