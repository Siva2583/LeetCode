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
17    List<Integer> l=new ArrayList<>();
18    public int kthSmallest(TreeNode r, int k) {
19        find(r);
20        Collections.sort(l);
21        return (int) l.get(k-1);
22        
23    }public void find(TreeNode r){
24        if(r==null) return;
25        l.add(r.val);
26        if(r.left!=null) find(r.left);
27        if(r.right!=null) find(r.right);
28        return;
29    }
30}