class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequencies = new HashMap<>();
        for (int i : nums) {
            frequencies.put(i, frequencies.getOrDefault(i, 0) + 1);
        }
        return frequencies.entrySet().stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
            .map(Map.Entry::getKey)
            .mapToInt(Integer::intValue)
            .limit(k)
            .toArray();
    }
}
