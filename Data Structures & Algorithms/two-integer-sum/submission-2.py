class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        diff_index = {}
        for i, j in enumerate(nums):
            if target - j in diff_index:
                return [diff_index[target - j], i]
            diff_index[j] = i
        return []