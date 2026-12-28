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
    public boolean isBalanced(TreeNode root) {
        if(root==null){
            return true;
        }
        int l=height(root.left);
        int r=height(root.right);
        if(!(Math.abs(r-l)<=1)) return false;
        boolean rh=isBalanced(root.right);
        boolean lh=isBalanced(root.left);
        if(rh && lh ) return true;
        return false;
    }
    private int height(TreeNode root){
        if(root==null) return 0;
        int l=height(root.left);
        int r=height(root.right);
        return (int) Math.max(l,r)+1;
    }
}