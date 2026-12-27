class Solution:
    def trap(self, height: List[int]) -> int:
        max_left = [0] * len(height)
        max_right = [0] * len(height)
        temp_max_left = 0
        temp_max_right = 0
        for i in range(len(height)):
            max_left[i] = temp_max_left
            temp_max_left = max(temp_max_left, height[i])
            max_right[len(height) - 1 - i] = temp_max_right
            temp_max_right = max(temp_max_right, height[len(height) - 1 - i])
        total = 0
        for i in range(len(height)):
            total += max(min(max_left[i], max_right[i]) - height[i], 0)
        return total