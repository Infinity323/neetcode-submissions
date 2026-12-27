class Solution {

    private List<List<Integer>> combinations = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<Integer> numsList = Arrays.stream(nums).boxed().collect(Collectors.toList());
        buildCombination(new ArrayList<>(), numsList, target);
        return this.combinations;
    }

    private void buildCombination(List<Integer> combination, List<Integer> nums, final int target) {
        int currentSum = combination.stream().mapToInt(Integer::intValue).sum();
        if (currentSum == target) {
            this.combinations.add(combination);
            return;
        }
        if (currentSum > target) {
            return;
        }
        for (int i = 0; i < nums.size(); i++) {
            List<Integer> newCombo = new ArrayList<>(combination);
            newCombo.add(nums.get(i));
            buildCombination(newCombo, nums.subList(i, nums.size()), target);
        }
    }
}
