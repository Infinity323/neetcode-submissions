class Solution {
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        while (l <= r) {
            System.out.println(String.format("%s,%s",l,r));
            int m = l + (r - l) / 2;
            int temp = nums[m];
            if (temp < target) {
                l = m + 1;
            } else if (temp > target) {
                r = m - 1;
            } else {
                return m;
            }
        }
        return -1;
    }
}
