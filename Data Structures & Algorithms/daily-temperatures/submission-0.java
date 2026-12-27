class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] distances = new int[temperatures.length];
        Deque<Integer> indices = new ArrayDeque<>();
        for (int i = 0; i < temperatures.length; i++) {
            while (!indices.isEmpty()) {
                int indexTemp = temperatures[indices.peek()];
                if (temperatures[i] <= indexTemp) {
                    break;
                }
                distances[indices.peek()] = i - indices.peek();
                indices.pop();
            }
            indices.push(i);
        }
        return distances;
    }
}
