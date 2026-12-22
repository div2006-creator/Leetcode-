class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int[] arr = new int[26];
        int n = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                arr[n++] = freq[i];
            }
        }

        if (n <= k) {
            return 0;
        }

        Arrays.sort(arr, 0, n);

        int ans = 0;

        for (int i = 0; i < n - k; i++) {
            ans += arr[i];
        }

        return ans;
    }
}