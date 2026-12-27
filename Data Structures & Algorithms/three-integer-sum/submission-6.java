class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> triplets = new ArrayList<>();
        for (int l = 0; l < nums.length - 2; l++) {
            int m = l + 1;
            int r = nums.length - 1;
            while (m < r) {
                int sum = nums[l] + nums[m] + nums[r];
                if (sum > 0) {
                    r--;
                } else if (sum < 0) {
                    m++;
                } else {
                    List<Integer> newTriplet = Arrays.asList(nums[l], nums[m], nums[r]);
                    if (!triplets.contains(newTriplet)) {
                        triplets.add(Arrays.asList(nums[l], nums[m], nums[r]));
                    }
                    m++;
                    r--;
                }
            }
        }
        return triplets;
    }
}
