class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        right = [1] * len(nums)
        left = [1] * len(nums)
        product = 1
        for i in range(len(nums) - 1):
            product *= nums[i]
            right[i + 1] = product
        product = 1
        for i in range(len(nums) - 1):
            product *= nums[len(nums) - i - 1]
            left[len(nums) - i - 2] = product
        return [x * y for x, y in zip(right, left)]