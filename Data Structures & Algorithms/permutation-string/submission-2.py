class Solution:
    def checkInclusion(self, s1: str, s2: str) -> bool:
        if len(s2) < len(s1):
            return False
        s1_frequency = [0] * 26
        s2_frequency = [0] * 26
        for c in s1:
            s1_frequency[ord(c) - ord('a')] += 1
        for i in range(len(s1) - 1):
            s2_frequency[ord(s2[i]) - ord('a')] += 1
        for i in range(len(s2) - len(s1) + 1):
            s2_frequency[ord(s2[i + len(s1) - 1]) - ord('a')] += 1
            if s2_frequency == s1_frequency:
                return True
            s2_frequency[ord(s2[i]) - ord('a')] -= 1
        return False