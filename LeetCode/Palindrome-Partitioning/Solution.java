1class Solution {
2
3    public boolean isPal(String s, int start, int end) {
4
5        while (start < end) {
6            if (s.charAt(start) != s.charAt(end))
7                return false;
8
9            start++;
10            end--;
11        }
12
13        return true;
14    }
15
16    public void recur(String s, List<List<String>> res,List<String> temp, int start) {
17        if (start == s.length()) {
18            res.add(new ArrayList<>(temp));
19            return;
20        }
21
22        for (int end = start; end < s.length(); end++) {
23
24            if (isPal(s, start, end)) {
25                temp.add(s.substring(start, end + 1));
26                recur(s, res, temp, end + 1);
27                temp.remove(temp.size() - 1);
28            }
29        }
30    }
31
32    public List<List<String>> partition(String s) {
33
34        List<List<String>> res = new ArrayList<>();
35        List<String> temp = new ArrayList<>();
36
37        recur(s, res, temp, 0);
38
39        return res;
40    }
41}