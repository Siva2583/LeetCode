1/**
2 * Definition for a binary tree node.
3 * public class TreeNode {
4 *     int val;
5 *     TreeNode left;
6 *     TreeNode right;
7 *     TreeNode() {}
8 *     TreeNode(int val) { this.val = val; }
9 *     TreeNode(int val, TreeNode left, TreeNode right) {
10 *         this.val = val;
11 *         this.left = left;
12 *         this.right = right;
13 *     }
14 * }
15 */
16class Solution {
17    public int geth(TreeNode r){
18        if(r==null) return 0;
19        return 1+Math.max(geth(r.left),geth(r.right));
20    }
21    public boolean isBalanced(TreeNode r) {
22        if(r==null) return true;
23        int lh=geth(r.left);
24        int rh=geth(r.right);
25        if(Math.abs(lh-rh)<=1){
26            return isBalanced(r.left) && isBalanced(r.right);
27        }
28        return false;
29
30        
31    }
32}