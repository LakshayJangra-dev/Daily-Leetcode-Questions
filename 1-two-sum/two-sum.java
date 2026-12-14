class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> st = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            int current = target-nums[i];
            if(st.containsKey(current)){
                return new int[]{st.get(current),i};
            }
            st.put(nums[i],i);
        }
        return new int[]{0,0};
    }
}