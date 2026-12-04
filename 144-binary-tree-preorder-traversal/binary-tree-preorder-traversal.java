/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<Integer> preorderTraversal(TreeNode root) {
        ArrayList<Integer> st = new ArrayList<Integer>();
        if(root==null) return st;
        preorder(root,st);
        return st;
    }
    public static void preorder(TreeNode root, ArrayList<Integer> st){
        if(root==null){
            return;
        }
        st.add(root.val);
        preorder(root.left,st);
        preorder(root.right,st);
    }
}