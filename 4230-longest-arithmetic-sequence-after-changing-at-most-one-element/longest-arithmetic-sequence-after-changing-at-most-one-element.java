class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] l = new int[n];
        int[] r = new int[n];

        Arrays.fill(l, 2);
        Arrays.fill(r, 2);

        l[0] = 1;
        r[n - 1] = 1;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {
                l[i] = l[i - 1] + 1;
            }
        }

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {
                r[i] = r[i + 1] + 1;
            }
        }

        int ans = Math.max(l[n - 2], r[1]) + 1;

        // Try replacing every middle element
        for (int i = 1; i < n - 1; i++) {

            int diff = nums[i + 1] - nums[i - 1];

            if (diff % 2 == 0) {
                diff /= 2;

                int a = 1;
                int b = 1;

                if (i > 1 &&
                    nums[i - 1] - nums[i - 2] == diff) {
                    a = l[i - 1];
                }

                if (i < n - 2 &&
                    nums[i + 2] - nums[i + 1] == diff) {
                    b = r[i + 1];
                }

                ans = Math.max(ans, a + b + 1);
            }

            ans = Math.max(ans, l[i - 1] + 1);
            ans = Math.max(ans, r[i + 1] + 1);
        }

        return ans;
    }
}