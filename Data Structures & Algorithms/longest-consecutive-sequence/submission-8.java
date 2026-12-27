class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = Arrays.stream(nums).boxed().collect(Collectors.toSet());
        int longest = 0;
        for (int n : numSet) {
            int currentLength = 0;
            if (!numSet.contains(n - 1)) {
                int temp = n;
                while (numSet.contains(temp)) {
                    temp++;
                    currentLength++;
                }
            }
            longest = Math.max(longest, currentLength);
        }
        return longest;
    }
}
