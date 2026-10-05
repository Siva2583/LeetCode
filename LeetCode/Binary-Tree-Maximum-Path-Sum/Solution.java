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
17    int max = Integer.MIN_VALUE;
18
19    public int maxPathSum(TreeNode root) {
20        sum(root);
21        return max;
22    }
23
24    public int sum(TreeNode root) {
25        if (root == null) return 0;
26
27        int ls = sum(root.left);
28        int rs = sum(root.right);
29
30        if (ls < 0) ls = 0;
31        if (rs < 0) rs = 0;
32
33        max = Math.max(max, ls + rs + root.val);
34
35        return root.val + Math.max(ls, rs);
36    }
37}