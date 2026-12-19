class Solution {
    public String digitSum(String s, int k) {
        while(s.length()>k){
            StringBuilder sb = new StringBuilder();
             for(int i = 0; i < s.length(); i+=k){
            int end  = Math.min(i + k, s.length());
            String group = s.substring(i, end);
            int split = 0;
            for(int j = 0; j < group.length(); j++){
                split += (group.charAt(j)) - '0';
            }
            sb.append(split);
        }
        s = sb.toString();
        }

        return s;
       
    }
}