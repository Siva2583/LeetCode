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
17    int k=0;
18    public int goodNodes(TreeNode r) {
19        //int k=0;
20        find(r,r.val);
21        return k;
22    }
23    public void find(TreeNode r,int curmax){
24        if(r==null) return;
25        if(r.val>=curmax){
26            k++;
27            curmax=r.val;
28        }
29        find(r.left,curmax);
30        find(r.right,curmax);
31        return;
32    }
33}