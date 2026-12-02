/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    TreeNode ans=null;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        fun(root,p,q);
        return ans;

    }
    public int fun(TreeNode node,TreeNode p,TreeNode q){
        if(node == null) return 0;
        int l=fun(node.left,p,q);
        int r=fun(node.right,p,q);
        int self=0;
        if(node==p || node==q) self=1;
        int total=l+r+self;
        if(total==2 && ans== null) ans=node;
        return total;

    }
}