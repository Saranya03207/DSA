class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        HashMap<Character,Integer> hm=new HashMap<>();
        int max=0;
        
        int L=0;
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
           
            if(hm.containsKey(c)){
                L=Math.max(hm.get(c)+1,L);
            }
                hm.put(c,i);
             
            if(max<(i-L)+1){
                max=(i-L)+1;
            }
        }
        
        return max;
    }
}