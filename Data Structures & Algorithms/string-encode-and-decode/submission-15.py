class Solution:
    delim = "#"

    def encode(self, strs: List[str]) -> str:
        encoded = ""
        for s in strs:
            encoded += str(len(s)) + self.delim + s
        return encoded

    def decode(self, s: str) -> List[str]:
        print(s)
        decoded = []
        ptr = 0
        while ptr < len(s):
            count_s = ""
            while s[ptr] != self.delim:
                count_s += s[ptr]
                ptr += 1
            count = int(count_s)
            decoded.append(s[ptr + 1:ptr + 1 + count])
            ptr += 1 + count
        return decoded