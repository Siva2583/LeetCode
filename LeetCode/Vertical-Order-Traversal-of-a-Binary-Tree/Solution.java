1class Solution {
2    class NodeInfo implements Comparable<NodeInfo> {
3        int row, val;
4        NodeInfo(int row, int val) {
5            this.row = row;
6            this.val = val;
7        }
8        public int compareTo(NodeInfo other) {
9            if (this.row != other.row) {
10                return Integer.compare(this.row, other.row);
11            }
12            return Integer.compare(this.val, other.val);
13        }
14    }
15
16    public HashMap<Integer, List<NodeInfo>> h = new HashMap<>();
17
18    public void seti(TreeNode r, int col, int row) {
19        if (r == null) return;
20        List<NodeInfo> list = h.getOrDefault(col, new ArrayList<>());
21        list.add(new NodeInfo(row, r.val));
22        Collections.sort(list);
23        h.put(col, list);
24        seti(r.left, col - 1, row + 1);
25        seti(r.right, col + 1, row + 1);
26    }
27
28    public List<List<Integer>> verticalTraversal(TreeNode r) {
29        List<List<Integer>> l = new ArrayList<>();
30        if (r == null) return l;
31        seti(r, 0, 0);
32        List<Integer> key = new ArrayList<>(h.keySet());
33        Collections.sort(key);
34        for (int k : key) {
35            List<NodeInfo> nodeInfos = h.get(k);
36            List<Integer> sortedVals = new ArrayList<>();
37            for (NodeInfo ni : nodeInfos) {
38                sortedVals.add(ni.val);
39            }
40            l.add(sortedVals);
41        }
42        return l;
43    }
44}