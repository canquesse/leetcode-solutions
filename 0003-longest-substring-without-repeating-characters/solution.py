class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        last_seen = {}
        left = 0
        max_length = 0

        for right, current in enumerate(s):
            left = max(left, last_seen.get(current, 0))
            last_seen[current] = right + 1
            max_length = max(max_length, right - left + 1)

        return max_length
