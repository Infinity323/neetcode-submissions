class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] taskFrequencies = new int[26];
        for (char task : tasks) {
            taskFrequencies[task - 'A']++;
        }
        Queue<Character> mostFrequentTasks = new PriorityQueue<>(
                (a, b) -> taskFrequencies[b - 'A'] - taskFrequencies[a - 'A']);
        for (int i = 0; i < taskFrequencies.length; i++) {
            if (taskFrequencies[i] > 0) {
                mostFrequentTasks.add((char) (i + 'A'));
            }
        }
        System.out.println(mostFrequentTasks);
        Queue<int[]> scheduler = new ArrayDeque<>();
        int cycles = 0;
        while (!mostFrequentTasks.isEmpty() || !scheduler.isEmpty()) {
            cycles++;
            if (!mostFrequentTasks.isEmpty()) {
                char nextTask = mostFrequentTasks.poll();
                taskFrequencies[nextTask - 'A']--;
                if (taskFrequencies[nextTask - 'A'] > 0) {
                    scheduler.add(new int[] { nextTask - 'A', cycles + n });
                }
            } else {
                cycles = scheduler.peek()[1];
            }

            if (!scheduler.isEmpty() && scheduler.peek()[1] == cycles) {
                mostFrequentTasks.add((char) (scheduler.poll()[0] + 'A'));
            }
        }
        return cycles;
    }
}
