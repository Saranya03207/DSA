class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        for(int vadi:bulbs){
            if(ans.contains(vadi)){
                ans.remove(Integer.valueOf(vadi));
            }else{
                ans.add(vadi);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}