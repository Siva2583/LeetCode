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
17    public static TreeNode getMin(TreeNode n){
18        while(n.left!=null){
19            n=n.left;
20        }return n;
21    }
22    public TreeNode deleteNode(TreeNode r, int key) {
23        if(r==null) return null;
24        if(key>r.val){
25            r.right=deleteNode(r.right,key);
26        }else if(r.val>key){
27            r.left=deleteNode(r.left,key);
28        }else{
29            if(r.left==null) return r.right;
30            else if(r.right==null) return r.left;
31            TreeNode curr=getMin(r.right);
32            r.val=curr.val;
33            r.right=deleteNode(r.right,curr.val);
34        }
35        return r;
36        
37    }
38}