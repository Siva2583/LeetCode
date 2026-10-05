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
17    public List<Integer> rightSideView(TreeNode r) {
18        List<Integer> l=new ArrayList<>();
19        dep(r,l,0);
20        return l;
21        
22    }
23    public void dep(TreeNode r,List<Integer> l,int d){
24        if(r==null) return;
25        if(d==l.size()) l.add(r.val);
26        dep(r.right,l,d+1);
27        dep(r.left,l,d+1);
28        return;
29    }
30}