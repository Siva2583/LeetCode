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
17    public TreeNode searchBST(TreeNode curr, int tar) {
18        if(curr==null) return curr;
19        while(curr!=null){
20            if(curr.val==tar){
21                return curr;
22            }
23            else if(curr.val>tar){
24                curr=curr.left;
25            }else{
26                curr=curr.right;
27            }
28        }
29        return null;
30    }
31}