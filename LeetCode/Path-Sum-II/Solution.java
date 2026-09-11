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
16 
17class Solution {
18    List<List<Integer>> ll=new ArrayList<>();
19    public List<List<Integer>> pathSum(TreeNode r, int t) {
20        //List<List<Integer>> ll=new ArrayList<>();
21        if(r==null) return ll;
22        //if(t==0 && r!=null) return false; 
23        compute(r,t,0,new ArrayList<Integer>());
24        return ll;
25        
26    }
27    public void compute(TreeNode r,int t,int curr,ArrayList<Integer> l){
28        if(r==null) return;
29        curr+=r.val;
30        l.add(r.val);
31        if(t==curr && (r.left==null && r.right==null)){
32            //l.add(r.val);
33            ll.add(new ArrayList<>(l));
34            
35        } 
36        //if(curr>t) return;
37        else {
38            compute(r.left,t,curr,l);
39        //curr-=l.get(l.size()-1);
40        compute(r.right,t,curr,l);
41        }
42    
43        l.remove(l.size()-1);
44    }
45}