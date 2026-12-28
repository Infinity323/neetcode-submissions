class Solution:
    def minWindow(self, s: str, t: str) -> str:
        if not t or not s:
            return ""

        t_dict = Counter(t)
        window_dict = defaultdict(int)

        have, need = 0, len(t_dict)
        l = 0
        min_len = float("inf")
        min_start = 0

        for r, c in enumerate(s):
            window_dict[c] += 1

            if c in t_dict and window_dict[c] == t_dict[c]:
                have += 1

            while have == need:
                if (r - l + 1) < min_len:
                    min_len = r - l + 1
                    min_start = l

                window_dict[s[l]] -= 1

                if s[l] in t_dict and window_dict[s[l]] < t_dict[s[l]]:
                    have -= 1

                l += 1

        return "" if min_len == float("inf") else s[min_start : min_start + min_len]
