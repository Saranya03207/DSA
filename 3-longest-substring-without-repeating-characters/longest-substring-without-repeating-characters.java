class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        HashMap<Character,Integer> hm=new HashMap<>();
        int max=0;
        
        int L=0;
        int start=0;
        int end=0;
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            hm.put(c,hm.getOrDefault(c,0)+1);
            while(hm.get(c)>1){
                char ch=s.charAt(L);
                hm.put(ch,hm.get(ch)-1);
                if(hm.get(ch)==0){
                    hm.remove(ch);
                }
                L++;
            }
            if(max<hm.size()){
                max=hm.size();
                start=L;
                end=i;
            }
        }
        
        return max;
    }
}