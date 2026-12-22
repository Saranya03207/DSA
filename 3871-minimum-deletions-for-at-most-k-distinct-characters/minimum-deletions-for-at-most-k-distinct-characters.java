class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
        }

        ArrayList<Integer> list = new ArrayList<>(hm.values());
        Collections.sort(list);
        int ans = 0;
        while(list.size() > k){
            ans += list.get(0);
            list.remove(0);
        }
        return ans;
    }
}