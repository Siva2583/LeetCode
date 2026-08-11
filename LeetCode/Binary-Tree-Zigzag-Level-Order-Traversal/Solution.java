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
17    public List<List<Integer>> zigzagLevelOrder(TreeNode r) {
18        List<List<Integer>> l=new ArrayList<>();
19        Queue<TreeNode> q=new LinkedList<>();
20        if(r==null) return l;
21        q.offer(r);
22        int k=0;
23        while(!(q.isEmpty())){
24            List<Integer> s=new ArrayList<>();
25            int a=q.size();
26            k++;
27            while(a-- >0){
28                TreeNode curr=q.poll();
29                s.add(curr.val);
30                if(curr.left!=null) q.offer(curr.left);
31                if(curr.right!=null) q.offer(curr.right);
32
33            }if(k%2==0){
34                Collections.reverse(s);
35            }
36            l.add(s);
37        }
38        return l;
39        
40    }
41}