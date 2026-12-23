class Solution {
    public String replaceDigits(String s) {
        char[] result = s.toCharArray();
        for (int i = 1; i < s.length(); i += 2) {
            result[i] = (char)(result[i] + result[i - 1] - '0');
        }
        return new String(result);
    }
}