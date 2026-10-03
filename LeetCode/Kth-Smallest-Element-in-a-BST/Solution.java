1class Solution {
2    private int count;
3    private int answer;
4
5    public int kthSmallest(TreeNode root, int k) {
6        inorder(root, k);
7        return answer;
8    }
9
10    private boolean inorder(TreeNode node, int k) {
11        if (node == null) return false;
12
13        if (inorder(node.left, k)) return true;
14
15        if (++count == k) {
16            answer = node.val;
17            return true;
18        }
19
20        return inorder(node.right, k);
21    }
22}