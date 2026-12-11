class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> st = new ArrayList<>();
        int target = nums.length/3;
        HashMap<Integer,Integer> st2 =new HashMap<>();
        for(int n : nums){
            st2.put(n,st2.getOrDefault(n,0)+1);
        }
        for(int num : st2.keySet()){
            if(st2.get(num)>target){
                st.add(num);
            }
        }
        return st;
    }
}