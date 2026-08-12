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
17    public List<List<Integer>> levelOrderBottom(TreeNode r) {
18        List<List<Integer>> le=new ArrayList<>();
19        Queue<TreeNode> q=new LinkedList<>();
20        if (r == null) {
21        return le;
22}
23        q.offer(r);
24        while(!(q.isEmpty())){
25            int len=q.size();
26            List<Integer> l=new ArrayList<>();
27            while(len-- >0){
28                TreeNode curr=q.poll();
29                l.add(curr.val);
30                if(curr.left!=null) q.offer(curr.left);
31                if(curr.right!=null) q.offer(curr.right);
32
33            }
34            le.add(l);
35
36        }
37        Collections.reverse(le);
38        return le;
39        
40    }
41}