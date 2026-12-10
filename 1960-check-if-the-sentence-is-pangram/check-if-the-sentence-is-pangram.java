class Solution {
    public boolean checkIfPangram(String sentence) {
        HashSet<Character> st = new HashSet<>();
        char[] ch = sentence.toCharArray();
        for(char c : ch){
            st.add(c);
        }
        if(st.size()==26){
            return true;
        }
        return false;
    }
}