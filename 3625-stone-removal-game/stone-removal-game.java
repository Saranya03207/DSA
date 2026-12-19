class Solution {
    public boolean canAliceWin(int n) {
        if(n <= 9){
            return false;
        }
        if(n == 10){
            return true;
        }
        int i = 0;
        int remove = 10;
        boolean alice = false;
        boolean bob = false;
        while(n >= remove){
            n-=remove;
            remove--;
            if(i % 2 == 0){
                alice = true;
                bob = false;
            }else{
                bob = true;
                alice =  false;
            }
            i++;
        }
        if(alice){
            return true;
        }
        return false;
    }
}