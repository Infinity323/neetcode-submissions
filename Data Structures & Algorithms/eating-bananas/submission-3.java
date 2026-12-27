class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = Arrays.stream(piles).max().getAsInt();
        int minK = r;
        while (l <= r) {
            int time = 0;
            int k = (l + r) / 2;
            for (int pile : piles) {
                time += Math.ceil((double) pile / k);
            }
            if (time <= h) {
                minK = k;
                r = k - 1;
            } else {
                l = k + 1;
            }

        }
        return minK;
    }
}
