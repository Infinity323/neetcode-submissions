class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        s_chars = [0] * 26
        t_chars = [0] * 26
        for i in s:
            s_chars[ord(i) - ord('a')] += 1
        for i in t:
            t_chars[ord(i) - ord('a')] += 1
        return s_chars == t_chars