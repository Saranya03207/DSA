class Solution {
    public static boolean d(char a,char b){
        int diff = Math.abs(a-b);
        return  diff == 1 || diff == 25;
    }  
    public String resultingString(String s) {
        if(s.length()<=1){
            return s;
        }
    
        StringBuilder sb = new StringBuilder();
       
        for(char ch : s.toCharArray()){
            int len = sb.length();
          

            if(len>0 && d(sb.charAt(len-1),ch)){
                sb.setLength(len-1);
            }else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}