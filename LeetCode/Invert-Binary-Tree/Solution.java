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
17    public TreeNode invertTree(TreeNode r) {
18        if(r==null) return null;
19        Queue<TreeNode> q=new LinkedList<>();
20        q.offer(r);
21        while(!(q.isEmpty())){
22            int a=q.size();
23            while(a-- >0){
24                
25                TreeNode curr=q.poll();
26                TreeNode temp=(curr.left);
27                (curr.left)=(curr.right);
28                (curr.right)=temp;
29                if(curr.left!=null) q.offer(curr.left);
30                if(curr.right!=null) q.offer(curr.right);
31                
32            }
33
34        }
35        return r;
36        
37    }
38}