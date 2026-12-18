class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        int large = nums[nums.length-1];
        int small = nums[0];  
        ArrayList<Integer> l = new ArrayList<>();
        int[] hs = new int[101];
        for(int n : nums){
            hs[n]++;
        }
        for(int i = small; i <= large; i++){
            if(hs[i] == 0)
            l.add(i);
        }

        return l;
    }
}