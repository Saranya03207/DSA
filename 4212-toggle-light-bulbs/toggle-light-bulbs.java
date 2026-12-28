class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> ans = new HashSet<>();
        for(int vadi:bulbs){
            if(!ans.add(vadi)){
                ans.remove(vadi);
            }
        }
        List<Integer> res = new ArrayList<>(ans);
        Collections.sort(res);
        return res;
    }
}