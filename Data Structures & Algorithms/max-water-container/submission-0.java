class Solution {
    public int maxArea(int[] heights) {
        int maxArea = 0;
        int l = 0;
        int r = heights.length - 1;
        while (l < r) {
            int currentArea = (r - l) * Math.min(heights[l], heights[r]);
            maxArea = Math.max(currentArea, maxArea);
            if (heights[l] < heights[r]) {
                l++;
            } else {
                r--;
            }
        }
        return maxArea;
    }
}
