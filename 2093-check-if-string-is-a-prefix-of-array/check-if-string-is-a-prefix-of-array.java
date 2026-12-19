class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int j = 0;
        StringBuilder sb = new StringBuilder();
        while(j < words.length && i < s.length()){
             if(s.startsWith(words[j],i)){
                sb.append(words[j]);
                i = i + words[j].length();
            }else{
                break;
            }
            j++;
        }
        return sb.toString().equals(s);
    }
}