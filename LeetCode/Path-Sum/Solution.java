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
17    boolean b=false;
18    public boolean hasPathSum(TreeNode r, int t) {
19        if(r==null) return false;
20        //if(t==0 && r!=null) return false; 
21        compute(r,t,0);
22        return b;
23        
24    }
25    public void compute(TreeNode r,int t,int curr){
26        if(r==null) return;
27        curr+=r.val;
28        if(t==curr && (r.left==null && r.right==null)) b=true;
29        //if(curr>t) return;
30        compute(r.left,t,curr);
31        compute(r.right,t,curr);
32        return;
33    }
34}