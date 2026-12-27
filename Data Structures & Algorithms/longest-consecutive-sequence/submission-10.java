class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = Arrays.stream(nums).boxed().collect(Collectors.toSet());
        int longest = 0;
        for (int n : nums) {
            if (numSet.contains(n - 1)) {
                continue;
            }
            int currentLength = 1;
            int temp = n;
            while (numSet.contains(temp + 1)) {
                currentLength++;
                temp++;
            }
            longest = Math.max(longest, currentLength);
        }
        return longest;
    }
}
