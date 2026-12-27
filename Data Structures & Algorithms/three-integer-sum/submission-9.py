class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        answer = []
        nums.sort()
        for i in range(len(nums) - 2):
            l = i + 1
            r = len(nums) - 1
            while l < r:
                temp = nums[i] + nums[l] + nums[r]
                if temp < 0:
                    l += 1
                elif temp > 0:
                    r -= 1
                else:
                    temp = [nums[i], nums[l], nums[r]]
                    if temp not in answer:
                        answer.append(temp)
                    l += 1
        return answer
            