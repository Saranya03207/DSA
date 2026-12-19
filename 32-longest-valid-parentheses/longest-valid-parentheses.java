class Solution {
    public int longestValidParentheses(String s) {
        if(s.length() <= 1){
            return 0;
        }
        int i = 0;
        int maxCnt = 0;
        Stack<Integer> dappa = new Stack<>();
        dappa.push(-1);
        while(i<s.length()){
            char ch = s.charAt(i);
            if(ch == '('){
                dappa.push(i);
            }
            else{
                dappa.pop();
                if(dappa.isEmpty()){
                    dappa.push(i);
                }else{
                    maxCnt = Math.max(maxCnt,i - dappa.peek());
                }
            }
            i++;
        }
        return maxCnt;
    }
}