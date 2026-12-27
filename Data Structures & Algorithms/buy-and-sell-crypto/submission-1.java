class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int buyDay = 0;
        for (int sellDay = 0; sellDay < prices.length; sellDay++) {
            int currentProfit = prices[sellDay] - prices[buyDay];
            if (currentProfit < 0) {
                buyDay = sellDay;
            }
            maxProfit = Math.max(maxProfit, currentProfit);
        }
        return maxProfit;
    }
}
