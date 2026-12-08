class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int left = 0;
        int length =0;
        int maxLength =0;
        Set<Character> set= new HashSet<>();

        for(int i = 0; i< s.length(); i++){
            while(set.contains(s.charAt(i))){
                set.remove(s.charAt(left));
                left++;
                length--;
            }
            set.add(s.charAt(i));
            length++;
            maxLength = Math.max(maxLength, length);
        }

        return maxLength;
}
}