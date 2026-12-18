class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        int large = nums[nums.length-1];
        int small = nums[0];  
        ArrayList<Integer> l = new ArrayList<>();
        HashSet<Integer> hs = new HashSet<>();
        for(int summa : nums){
            hs.add(summa);
        }
        for(int i = small; i < large; i++){
            if(!hs.contains(i+1))
            l.add(i+1);
        }

        return l;
    }
}