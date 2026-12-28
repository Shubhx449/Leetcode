class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] arr = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v), right = Math.min(n - 1, i + v);
                arr[left]++;
                if (right + 1 < n)
                    arr[right + 1]--;
            }
        }
        int[] nums = new int[n];
        int temp = 0;
        for (int i = 0; i < n; i++) {
            temp += arr[i];
            nums[i] = temp;
        }
        int ans = 0, i = 0;
        while (i < n) {
            if (nums[i] > 0)
                i++;
            else {
                int len = 0;
                while (i < n && nums[i] == 0) {
                    len++;
                    i++;
                }
                ans += (len + 2) / 3;
            }
        }
        return ans;
    }
}