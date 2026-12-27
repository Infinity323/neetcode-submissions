class Solution {
    public int[] productExceptSelf(int[] nums) {
        int product = 1;
        int zeroCount = 0;
        for (int i : nums) {
            if (i != 0) {
                product *= i;
            } else {
                zeroCount++;
            }
        }
        if (zeroCount > 1) {
            return new int[nums.length];
        }
        for (int i = 0; i < nums.length; i++) {
            if (zeroCount > 0) {
                nums[i] = nums[i] == 0 ? product : 0;
            } else {
                nums[i] = product / nums[i];
            }
        }
        return nums;
    }
}  
