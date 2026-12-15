class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        
        
        int max1=0;
        int s=0;
        for(int i=0;i<mat.length;i++){
            int count=0;
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]==1){
                    count++;
                }
            }
            if(max1<count){
                max1=count;
                s=i;
            }
        }

        return new int[]{s,max1};
    }
}