class Solution {
    public String minWindow(String s, String t) {
        if(s.length()<t.length()){
            return "";
        }

        HashMap<Character,Integer> need=new HashMap<>();
        HashMap<Character,Integer> win=new HashMap<>();

        for(int i=0;i<t.length();i++){
            char ch=t.charAt(i);
            need.put(ch,need.getOrDefault(ch,0)+1);
        }

        int left=0;
        int start=0;
        int minL=Integer.MAX_VALUE;
        int formed=0;
        int required=need.size();

        for(int right=0;right<s.length();right++){

            char c=s.charAt(right);

            win.put(c,win.getOrDefault(c,0)+1);

            if(need.containsKey(c) && need.get(c).intValue()==win.get(c).intValue()){
                formed++;
            }

            while(formed==required){
                
                if(right-left+1<minL){
                    minL=right-left+1;
                    start=left;
                }
                char leftchar=s.charAt(left);
                win.put(leftchar,win.get(leftchar)-1);
                if(need.containsKey(leftchar)&& win.get(leftchar).intValue()<need.get(leftchar).intValue()){
                    formed--;
                }
                left++;
            }
        }
        if(minL==Integer.MAX_VALUE){
            return "";
        }
        return s.substring(start,start+minL);

    }
}