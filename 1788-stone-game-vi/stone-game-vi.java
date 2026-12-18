class Solution {
    public int stoneGameVI(int[] aliceValues, int[] bobValues) {
        int[][] ans = new int[aliceValues.length][2];

        for(int i = 0; i < aliceValues.length; i++){
            ans[i][0] = aliceValues[i] + bobValues[i];
            ans[i][1] = i;
        }
        Arrays.sort(ans,(a,b) -> b[0] - a[0]);

        int aliceOdaTurn = 0;
        int bobOdaTurn = 0;
        for(int i = 0; i < ans.length; i++){
            int idx = ans[i][1];
            if(i % 2 == 0){
                aliceOdaTurn += aliceValues[idx];
            }else{
                bobOdaTurn += bobValues[idx];
            }
        }
        if(aliceOdaTurn > bobOdaTurn){
            return 1;
        }else if(aliceOdaTurn < bobOdaTurn){
            return -1;
        }
        return 0;
    }
}