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
17    public TreeNode getmini(TreeNode r){
18        while(r.left!=null) r=r.left;
19        return r;
20    }
21    public TreeNode deleteNode(TreeNode r, int k) {
22        if(r==null) return r;
23        if(r.val<k) r.right=deleteNode(r.right,k);
24        else if(r.val>k) r.left=deleteNode(r.left,k);
25        else{
26            if(r.left==null) return r.right;
27            if(r.right==null) return r.left;
28            TreeNode curr=getmini(r.right);
29            
30            r.val=curr.val;
31            r.right=deleteNode(r.right,r.val);
32            
33            
34        }
35        return r;
36    }
37}