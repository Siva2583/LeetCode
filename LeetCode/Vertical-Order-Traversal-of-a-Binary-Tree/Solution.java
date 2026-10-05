1import java.util.*;
2
3class Solution {
4    public List<List<Integer>> verticalTraversal(TreeNode root) {
5        List<int[]> nodes = new ArrayList<>();
6        dfs(root, 0, 0, nodes);
7        nodes.sort((a, b) -> {
8            if (a[0] != b[0]) return Integer.compare(a[0], b[0]);   
9            if (a[1] != b[1]) return Integer.compare(a[1], b[1]);    
10            return Integer.compare(a[2], b[2]);                     
11        });
12
13        List<List<Integer>> result = new ArrayList<>();
14        int prevCol = Integer.MIN_VALUE;
15        for (int[] node : nodes) {
16            int col=node[0],val=node[2];
17            if(prevCol!=col){
18                List<Integer> l=new ArrayList<>();
19                //l.add(val);
20                result.add(l);
21                prevCol=col;
22            }
23            result.get(result.size()-1).add(val);
24        }
25
26        return result;
27    }
28
29    private void dfs(TreeNode node, int row, int col, List<int[]> nodes) {
30        if (node == null) return;
31        nodes.add(new int[]{col, row, node.val});
32        dfs(node.left, row + 1, col - 1, nodes);
33        dfs(node.right, row + 1, col + 1, nodes); 
34    }
35}