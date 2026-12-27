class Solution {

    private List<List<Integer>> subsets = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> numsList = Arrays.stream(nums).boxed().collect(Collectors.toList());
        buildSubset(new ArrayList<>(), numsList);
        return subsets;
    }

    private void buildSubset(List<Integer> currentSubset, List<Integer> nums) {
        if (nums.isEmpty()) {
            subsets.add(currentSubset);
            return;
        }
        Integer n = nums.get(0);
        buildSubset(new ArrayList<>(currentSubset), nums.subList(1, nums.size()));
        currentSubset.add(n);
        buildSubset(currentSubset, nums.subList(1, nums.size()));
    }
}
