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
16            int col = node[0], val = node[2];
17            if (col != prevCol) {
18                result.add(new ArrayList<>());
19                prevCol = col;
20            }
21            result.get(result.size() - 1).add(val);
22        }
23
24        return result;
25    }
26
27    private void dfs(TreeNode node, int row, int col, List<int[]> nodes) {
28        if (node == null) return;
29        nodes.add(new int[]{col, row, node.val});
30        dfs(node.left, row + 1, col - 1, nodes);
31        dfs(node.right, row + 1, col + 1, nodes); 
32    }
33}