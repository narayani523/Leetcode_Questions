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
        if(((Math.abs(r-l))<=1) != true){
            return false;
        }
        boolean r1=isBalanced(root.right);
        boolean r2=isBalanced(root.left);
        if(r1 && r2) return true;
        return false;
    }
    public int height(TreeNode root){
        if(root==null){
            return 0;
        }
        int l=height(root.left);
        int r=height(root.right);
        return((int)Math.max(l,r)+1);
    }
}