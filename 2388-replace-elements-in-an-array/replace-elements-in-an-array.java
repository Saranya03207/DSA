class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            if(hm.containsKey(operations[i][0])){
                int oldEle = operations[i][0];
                int idx = hm.get(oldEle);
                int newEle = operations[i][1];
                nums[idx]= newEle;
                hm.remove(oldEle);
                hm.put(newEle,idx);
            }
        }
        return nums;
    }
}