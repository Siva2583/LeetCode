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
17    private int maxi;
18    public int diameterOfBinaryTree(TreeNode r) {
19        maxi=0;
20        dep(r);
21        return maxi;
22        
23    }
24    public int dep(TreeNode r){
25        if(r==null) return 0;
26        int l=dep(r.left);
27        int ri=dep(r.right);
28        maxi=Math.max(maxi,(l+ri));
29        return 1+(Math.max(l,ri));
30    }
31}