class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";

        int[] need = new int[128];
        for (char c : t.toCharArray()) {
            need[c]++;
        }

        int left = 0;
        int missing = t.length();   // characters still required
        int start = 0;
        int minLen = Integer.MAX_VALUE;

        for (int right = 0; right < s.length(); right++) {
            // Take s[right] into the window
            if (need[s.charAt(right)]-- > 0) {
                missing--;
            }

            // Window is valid: shrink from the left
            while (missing == 0) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }
                // Drop s[left]; if it was required, the window becomes invalid
                if (++need[s.charAt(left)] > 0) {
                    missing++;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}