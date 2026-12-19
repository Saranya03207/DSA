class Solution {
    public int longestMonotonicSubarray(int[] arr) {
        if(arr.length == 1){
            return 1;
        }
        int increasing = 1;
        int decreasing = 1;
        int maxInc = 0;
        int maxDec = 0;
        for(int i = 1; i < arr.length; i++){
            if(arr[i-1] < arr[i]){
                increasing++;
            }
            else{
                increasing = 1;
            }
            if(maxInc < increasing){
                    maxInc = increasing;
            }
        }
        for(int i = 1; i < arr.length; i++){
            if(arr[i-1] > arr[i]){
                decreasing++;
            }
            else{
                decreasing = 1;
            }
            if(maxDec < decreasing){
                    maxDec = decreasing;
            }
        }
        return Math.max(maxInc,maxDec);
    }
}