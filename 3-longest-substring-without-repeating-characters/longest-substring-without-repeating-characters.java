class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        HashMap<Character,Integer> hm=new HashMap<>();
        int max=0;
        char[] ch=new char[n];
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            ch[i]=c;
        }
        int L=0;
        for(int i=0;i<n;i++){
            hm.put(ch[i],hm.getOrDefault(ch[i],0)+1);
            while(hm.get(ch[i])>1){
                hm.put(ch[L],hm.get(ch[L])-1);
                if(hm.get(ch[L])==0){
                    hm.remove(ch[L]);
                }
                L++;
            }
            if(max<hm.size()){
                max=hm.size();
            }
        }
        return max;
    }
}