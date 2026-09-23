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
17    public TreeNode getmaxi(TreeNode r){
18        while(r.right!=null) r=r.right;
19        return r;
20    }
21    public TreeNode deleteNode(TreeNode r, int key) {
22        if(r==null) return r;
23        if(r.val<key){
24            r.right=deleteNode(r.right,key);
25        }else if(r.val>key){
26            r.left=deleteNode(r.left,key);
27        }else{
28            if(r.right==null) return r.left;
29            if(r.left==null) return r.right;
30            TreeNode curr=getmaxi(r.left);
31            r.val=curr.val;
32            r.left=deleteNode(r.left,curr.val);
33        }
34        return r;
35    }
36}