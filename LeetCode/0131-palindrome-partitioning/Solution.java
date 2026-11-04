class Solution {

    public boolean isPal(String s, int start, int end) {

        while (start < end) {
            if (s.charAt(start) != s.charAt(end))
                return false;

            start++;
            end--;
        }

        return true;
    }

    public void recur(String s, List<List<String>> res,List<String> temp, int start) {
        if (start == s.length()) {
            res.add(new ArrayList<>(temp));
            return;
        }

        for (int end = start; end < s.length(); end++) {

            if (isPal(s, start, end)) {
                temp.add(s.substring(start, end + 1));
                recur(s, res, temp, end + 1);
                temp.remove(temp.size() - 1);
            }
        }
    }

    public List<List<String>> partition(String s) {

        List<List<String>> res = new ArrayList<>();
        List<String> temp = new ArrayList<>();

        recur(s, res, temp, 0);

        return res;
    }
}