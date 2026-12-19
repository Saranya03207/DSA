class Solution {
    public int gcd(int a, int b){
        while(b!=0){
            int temp = b;
            b = a % b;
            a = temp; 
        }
        return a;
    }
    public int lcm(int a, int b){
         if (a == 0 || b == 0) {
            return 0;
        }
        return Math.abs(a / gcd(a, b)) * Math.abs(b);
    }
    public int maxLength(int[] nums) {
        int maxLen = 0;
        for(int i = 0; i < nums.length; i++){
            long prod = 1;
            int gcdP = 0;
            int lcmP = 1;
            for(int j = i; j < nums.length; j++){
                prod *= nums[j];
                 gcdP = gcd(gcdP, nums[j]);
                 lcmP = lcm(lcmP, nums[j]);
                if(prod == gcdP * lcmP && maxLen < j - i +1){
                    maxLen = j - i + 1;
                } 
            }
        }   
        return maxLen;
    }
}