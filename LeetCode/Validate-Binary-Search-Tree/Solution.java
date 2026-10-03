1class Solution {
2    public boolean isValidBST(TreeNode root) {
3        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
4    }
5
6    private boolean isValid(TreeNode node, long low, long high) {
7        if (node == null) return true;
8        if (node.val <= low || node.val >= high) return false;
9
10        return isValid(node.left, low, node.val)
11            && isValid(node.right, node.val, high);
12    }
13}