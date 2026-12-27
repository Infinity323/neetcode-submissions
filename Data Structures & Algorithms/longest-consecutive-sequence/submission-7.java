class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;
        Arrays.sort(nums);
        int longest = 0;
        int current = 1;
        int previous = nums[0];
        System.out.println(Arrays.toString(nums));
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == previous)
                continue;
            if (nums[i] - previous == 1) {
                current++;
            } else {
                longest = Math.max(current, longest);
                current = 1;
            }
            previous = nums[i];
        }
        return Math.max(current, longest);
    }
}
