class Solution:
    def trap(self, height: List[int]) -> int:
        l = 0
        r = len(height) - 1
        max_left = height[l]
        max_right = height[r]
        total = 0
        while l < r:
            if height[l] < height[r]:
                l += 1
                total += max(min(max_left, max_right) - height[l], 0)
                max_left = max(max_left, height[l])
            else:
                r -= 1
                total += max(min(max_left, max_right) - height[r], 0)
                max_right = max(max_right, height[r])

        return total