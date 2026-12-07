class Solution {
    public int minimumBuckets(String hamsters) {
        if (("H" + hamsters + "H").contains("HHH")) return -1;
        int n = hamsters.length();
        int c1 = n - hamsters.replace("H", "").length();
        int c2 = (n - hamsters.replace("H.H", "").length()) / 3;
        return c1 - c2;
    }
}