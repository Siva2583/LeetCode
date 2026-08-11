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
17    public List<List<Integer>> levelOrderBottom(TreeNode root) {
18        List<List<Integer>> l=new ArrayList<>();
19        Deque<TreeNode> q=new ArrayDeque<>();
20        if(root==null) return l;
21        q.add(root);
22        while(q.size()>0){
23            int len=q.size();
24            List<Integer> t=new ArrayList<>();
25            while(len-- >0){
26                TreeNode val=q.poll();
27                t.add(val.val);
28                if(val.left !=null) q.offer(val.left);
29                if(val.right !=null) q.offer(val.right);
30            }
31            l.add(t);
32        }
33        Collections.reverse(l);
34        return l;
35        
36    }
37}