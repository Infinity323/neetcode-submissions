class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int i : nums) {
            counts.merge(i, 1, Integer::sum);
        }
        Queue<Map.Entry<Integer, Integer>> heap =
                new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());
        for (Map.Entry<Integer, Integer> count : counts.entrySet()) {
            heap.offer(count);
            if (heap.size() > k) {
                heap.poll();
            }
        }
        return heap.stream()
                .map(e -> e.getKey())
                .mapToInt(o -> (int) o)
                .toArray();
    }
}
