
class Solution {
    public String minWindow(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (m == 0 || n < m) {
            return "";
        }

        int[] hash = new int[128];

        for (int i = 0; i < m; i++) {
            hash[t.charAt(i)]++;
        }

        int left = 0;
        int right = 0;
        int count = 0;
        int minLen = Integer.MAX_VALUE;
        int start = -1;

        while (right < n) {

            if (hash[s.charAt(right)] > 0) {
                count++;
            }

            hash[s.charAt(right)]--;

            while (count == m) {

                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }

                // First restore the character frequency
                hash[s.charAt(left)]++;

                // Then check whether the window becomes invalid
                if (hash[s.charAt(left)] > 0) {
                    count--;
                }

                left++;
            }

            right++;
        }

        return start == -1 ? "" : s.substring(start, start + minLen);
    }
}
