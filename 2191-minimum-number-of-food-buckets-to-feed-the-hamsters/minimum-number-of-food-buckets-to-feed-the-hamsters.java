class Solution {
    public int minimumBuckets(String hamsters) {
        char[] ham = new char[hamsters.length()];
        int hamCnt = 0;
        for(int i=0;i<ham.length;i++){
            ham[i]=hamsters.charAt(i);
            if(ham[i]=='H'){
                hamCnt++;
            }
        } 
        boolean lastSeen = false;
        int foodcnt = 0;
        int feedCnt =0;
        for(int i=0;i<ham.length;i++){
            if(ham[i]=='H'){
                if(lastSeen){
                    feedCnt++;
                }
                else if(!lastSeen && i+1<ham.length && ham[i+1]=='.'){
                    ham[i+1]='F';
                    foodcnt++;
                    feedCnt++;
                }
                else if(i!=0 && ham[i-1]=='.'){
                    ham[i-1]='F';
                    foodcnt++;
                    feedCnt++;
                }else{
                    return -1;
                }
            }
            if(ham[i]=='F'){
                lastSeen = true;
            }else{
                lastSeen = false;
            }
        }
        return foodcnt;
    }
}