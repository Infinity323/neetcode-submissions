class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int upper = piles[piles.length - 1];
        int lower = 1;
        int minH = 0;
        // int k = 0;
        while (lower <= upper) {
            int k = (upper + lower) / 2;
            System.out.println(k);
            int tempH = 0;
            int tempHMinus1 = 0;
            for (int i = 0; i < piles.length; i++) {
                // System.out.println(Math.ceil(piles[i] / k));
                tempH += (int) Math.ceil((double) piles[i] / k);
                tempHMinus1 += (int) Math.ceil((double) piles[i] / (k - 1));
            }
            // System.out.println(String.format("%s, %s", tempH, tempHMinus1));
            if (tempH <= h && tempHMinus1 > h) {
                return k;
            } else if (tempH > h) {
                lower = k + 1;
            } else {
                upper = k - 1;
            }
        }
        return -1;
    }
}
