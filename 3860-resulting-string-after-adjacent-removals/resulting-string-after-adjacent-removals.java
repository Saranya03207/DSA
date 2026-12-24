class Solution {
    public String resultingString(String s) {
        if(s.length()<=1){
            return s;
        }
        Stack<Character> sk = new Stack<>();
        sk.push(s.charAt(0));
        for(int i = 1; i < s.length();i++){
            char ippo = s.charAt(i);
            if(!sk.isEmpty()){
                char minna=sk.peek();
                if(Math.abs(ippo-minna)==1 || Math.abs(ippo-minna)==25){
                    sk.pop();
                    continue;
                }
            }
            sk.push(ippo);
        }
        StringBuilder sb = new StringBuilder();
        while(!sk.isEmpty()){
            sb.append(sk.pop());
        }
        sb.reverse();
        return sb.toString();
    }
}