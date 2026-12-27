class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> triplets = new ArrayList<>();
        for (int l = 0; l < nums.length - 2; l++) {
            int m = l + 1;
            int r = nums.length - 1;
            while (m < r) {
                if (nums[l] + nums[m] + nums[r] > 0) {
                    r--;
                    continue;
                }
                if (nums[l] + nums[m] + nums[r] < 0) {
                    m++;
                    continue;
                }
                if (nums[l] + nums[m] + nums[r] == 0) {
                    System.out.println("match");
                    List<Integer> newTriplet = Arrays.asList(nums[l], nums[m], nums[r]);
                    if (!triplets.contains(newTriplet)) {
                        triplets.add(newTriplet);
                    }
                    m++;
                    continue;
                }
            }
        }
        return triplets;
    }
}
