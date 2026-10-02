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
17    public boolean isSymmetric(TreeNode r) {
18        if(r==null) return true;
19        return aresym(r,r);
20        
21    }
22    public boolean aresym(TreeNode a,TreeNode b){
23        //if(r==nul) return true;
24        if(a==null && b==null) return true;
25        if(a==null || b==null) return false;
26        return (a.val==b.val) && aresym(a.right,b.left) && aresym(a.left,b.right);
27    }
28}