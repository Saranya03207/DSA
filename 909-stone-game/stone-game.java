class Solution {
    public boolean stoneGame(int[] piles) {
        int alice = 0;
        int bob = 0;
        int i = 0;
        int j = piles.length-1;
        while(i <= j){
            if(piles[i] > piles[j]){
                alice +=  piles[i];
                i++;
            }else{
                alice +=  piles[j];
                j--;
            }
            if(piles[i] < piles[j]){
                bob += piles[i];
                i++;
            }else{
                bob += piles[j];
                j--;
            }
        }
        if(alice < bob){
            return false;
        }
        return true;
    }
}