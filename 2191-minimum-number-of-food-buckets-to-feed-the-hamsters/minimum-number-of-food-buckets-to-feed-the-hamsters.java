class Solution {
    public int minimumBuckets(String hamsters) {
        char[] ham = new char[hamsters.length()];
     
        for(int i=0;i<ham.length;i++){
            ham[i]=hamsters.charAt(i);
        } 
        int foodcnt = 0;
        for(int i=0;i<ham.length;i++){
            if(ham[i]=='H'){
                if(i > 0 && ham[i-1]=='F'){
                    continue;
                }
                if(i+1<ham.length && ham[i+1]=='.'){
                    ham[i+1]='F';
                    foodcnt++;
                }
                else if(i!=0 && ham[i-1]=='.'){
                    ham[i-1]='F';
                    foodcnt++;
                }else{
                    return -1;
                }
            }
        }
        return foodcnt;
    }
}