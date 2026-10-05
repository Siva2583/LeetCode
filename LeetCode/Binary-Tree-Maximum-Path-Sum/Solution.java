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
17    int maxi=Integer.MIN_VALUE;
18    public int maxPathSum(TreeNode r) {
19        find(r);
20        return maxi;
21        
22    }
23    public int find(TreeNode r){
24        if(r==null) return 0;
25        int ls=find(r.left);
26        int rs=find(r.right);
27        if(ls<0) ls=0;
28        if(rs<0) rs=0;
29        maxi=Math.max(maxi,ls+rs+r.val);
30        return Math.max(ls,rs)+r.val;
31    }
32}