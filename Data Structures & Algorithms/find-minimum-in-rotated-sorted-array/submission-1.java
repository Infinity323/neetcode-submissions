class Solution {
    public int findMin(int[] nums) {
        // find pivot
        int l = 0;
        int r = nums.length - 1;
        int min = nums[l];
        while (l <= r) {
            int m = (l + r) / 2;
            System.out.printf("m: %d%n", m);
            if (nums[r] > nums[l]) {
                min = Math.min(min, nums[l]);
                break;
            }
            min = Math.min(min, nums[m]);
            if (nums[m] >= nums[l]) {
                l = m + 1;
            } else {
                r = m - 1;
            }
        }
        return min;
    }
}
