class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        num_set = set(nums)
        longest = 0
        for n in num_set:
            if n - 1 in num_set:
                continue
            temp = 1
            while n + 1 in num_set:
                temp += 1
                n += 1
            longest = max(temp, longest)
        
        return longest