class Solution {
    public int[] twoSum(int[] nums, int target) {
        // as we go through nums, store the value and the index
        Map<Integer, Integer> differenceIndexes = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int difference = target - nums[i];
            if (differenceIndexes.containsKey(difference)) {
                return new int[]{ differenceIndexes.get(difference), i};
            }
            differenceIndexes.put(nums[i], i);
        }

        return new int[]{0, 0}; // technically impossible
    }
}
