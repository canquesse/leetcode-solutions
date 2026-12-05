import java.util.Arrays;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] lastSeen = new int[128];
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            char current = s.charAt(right);

            if (current >= lastSeen.length) {
                lastSeen = Arrays.copyOf(lastSeen, Character.MAX_VALUE + 1);
            }

            left = Math.max(left, lastSeen[current]);
            lastSeen[current] = right + 1;
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
