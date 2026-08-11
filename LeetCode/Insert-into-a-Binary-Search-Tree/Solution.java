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
17    public TreeNode insertIntoBST(TreeNode curr, int tar) {
18            if(curr==null) return new TreeNode(tar); 
19            else if(curr.val>tar){
20                curr.left=insertIntoBST(curr.left,tar);
21            }else{
22                curr.right=insertIntoBST(curr.right,tar);
23            }
24            return curr;
25        
26        
27    }
28}