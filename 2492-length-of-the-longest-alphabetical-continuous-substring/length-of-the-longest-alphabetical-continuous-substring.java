class Solution {
    public int longestContinuousSubstring(String s) {
        int n = s.length();
        int curr = 1; 
        int max = 1;

        for (int j = 1; j < n; j++) {
            if (s.charAt(j) == s.charAt(j - 1) + 1) {
                curr++;
            } else {
                curr = 1;
            }
            max = Math.max(max, curr);
        }

        return max;
    }
}