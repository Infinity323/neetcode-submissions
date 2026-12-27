class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int buyDay = 0;
        for (int sellDay = 0; sellDay < prices.length; sellDay++) {
            if (prices[sellDay] - prices[buyDay] < 0) {
                buyDay = sellDay;
            }
            maxProfit = Math.max(maxProfit, prices[sellDay] - prices[buyDay]);
        }
        return maxProfit;
    }
}
