class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        int totalRemoved = 0;
        for (int i = 0; i < intervals.length - 1; i++) {
            int[] current = intervals[i];
            int[] next = intervals[i + 1];
            if (next[0] < current[1]) {
                totalRemoved++;
                int minEnd = Math.min(next[1], current[1]);
                next[1] = minEnd;
                current[1] = minEnd;
            }
        }
        return totalRemoved;
    }
}
