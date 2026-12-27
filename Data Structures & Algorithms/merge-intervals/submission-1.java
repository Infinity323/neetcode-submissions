class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> merged = new ArrayList<>();
        int i = 0;
        int[] builder = intervals[0];
        while (i < intervals.length - 1) {
            if (builder[1] >= intervals[i + 1][0]) {
                builder[0] = Math.min(builder[0], intervals[i + 1][0]);
                builder[1] = Math.max(builder[1], intervals[i + 1][1]);
                i++;
            } else {
                merged.add(builder);
                i++;
                builder = intervals[i];
            }
        }
        merged.add(builder);
        return merged.toArray(new int[merged.size()][2]);
    }
}
