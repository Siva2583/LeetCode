import java.util.*;

class Solution {
    private int[] ans;

    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        ans = new int[n];
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; i++) arr[i] = new int[]{nums[i], i};

        sort(arr, 0, n - 1);

        List<Integer> res = new ArrayList<>();
        for (int x : ans) res.add(x);
        return res;
    }

    private void sort(int[][] arr, int l, int r) {
        if (l >= r) return;
        int m = l + (r - l) / 2;
        sort(arr, l, m);
        sort(arr, m + 1, r);
        merge(arr, l, m, r);
    }

    private void merge(int[][] arr, int l, int m, int r) {
        int[][] tmp = new int[r - l + 1][2];
        int i = l, j = m + 1, k = 0, c = 0;

        while (i <= m && j <= r) {
            if (arr[j][0] < arr[i][0]) {
                c++;
                tmp[k++] = arr[j++];
            } else {
                ans[arr[i][1]] += c;
                tmp[k++] = arr[i++];
            }
        }
        while (i <= m) {
            ans[arr[i][1]] += c;
            tmp[k++] = arr[i++];
        }
        while (j <= r) tmp[k++] = arr[j++];

        System.arraycopy(tmp, 0, arr, l, tmp.length);
    }
}