class Solution {
    public void backTrack(String digits, int idx, String ippo, List<String> ans, HashMap<Integer,String> asset){

        if(idx == digits.length()){
            ans.add(ippo);
            return;
        }

        int num = digits.charAt(idx) - '0';
        String kuda = asset.get(num);

        for(int i = 0; i < kuda.length(); i++){
            backTrack(digits,idx + 1, ippo + kuda.charAt(i), ans, asset);
        }   
    }
    public List<String> letterCombinations(String digits) {
        int n = digits.length();
        List<String> ans = new ArrayList<>();
        if(n == 0){
            return ans;
        }
        HashMap<Integer,String> asset = new HashMap<>();
        asset.put(2,"abc");
        asset.put(3,"def");
        asset.put(4,"ghi");
        asset.put(5,"jkl");
        asset.put(6,"mno");
        asset.put(7,"pqrs");
        asset.put(8,"tuv");
        asset.put(9,"wxyz");
        
        backTrack(digits, 0, "", ans, asset);
        return ans;
    }
}