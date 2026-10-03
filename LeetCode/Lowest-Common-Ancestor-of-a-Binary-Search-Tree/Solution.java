1/**
2 * Definition for a binary tree node.
3 * public class TreeNode {
4 *     int val;
5 *     TreeNode left;
6 *     TreeNode right;
7 *     TreeNode(int x) { val = x; }
8 * }
9 */
10
11class Solution {
12    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
13        TreeNode current = root;
14    while (current != null) {
15        if (p.val < current.val && q.val < current.val) {
16            current = current.left;
17        } else if (p.val > current.val && q.val > current.val) {
18            current = current.right;
19        } else {
20            return current;
21        }
22    }
23
24    return null; 
25    }
26}