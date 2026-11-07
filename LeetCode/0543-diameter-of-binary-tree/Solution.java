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
    private int maxi;
    public int diameterOfBinaryTree(TreeNode r) {
        maxi=0;
        dep(r);
        return maxi;
        
    }
    public int dep(TreeNode r){
        if(r==null) return 0;
        int l=dep(r.left);
        int ri=dep(r.right);
        maxi=Math.max(maxi,(l+ri));
        return 1+(Math.max(l,ri));
    }
}