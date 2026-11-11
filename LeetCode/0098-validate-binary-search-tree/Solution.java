class Solution {
    public boolean isValidBST(TreeNode root) {
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean isValid(TreeNode node, long low, long high) {
        if(node==null) return true;
        if(node.val>=high || node.val<=low) return false;
        return isValid(node.left,low,node.val) && isValid(node.right,node.val,high);
    }
}