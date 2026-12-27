class Solution {
    public int[][] kClosest(int[][] points, int k) {
        Queue<int[]> closest = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        // 0 is distance, 1 is index
        for (int i = 0; i < points.length; i++) {
            closest.add(new int[]{distance(points[i][0], points[i][1]), i});
        }
        int[][] result = new int[k][2];
        for (int i = 0; i < k; i++) {
            result[i] = points[closest.poll()[1]];
        }
        return result;
    }

    private int distance(int x, int y) {
        return x * x + y * y;
    }
}
