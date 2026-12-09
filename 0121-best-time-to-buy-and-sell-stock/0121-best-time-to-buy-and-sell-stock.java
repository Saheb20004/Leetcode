class Solution {
    public int maxProfit(int[] prices) {
        // key logic -> Buy Before Sell
        int n = prices.length;
        int profit = 0;
        int maxProfit = 0;
        int buy = prices[0];

        for(int i = 1; i < n; i++){
            profit = prices[i] - buy;
            maxProfit = Math.max(profit, maxProfit); // maximize the profit
            buy = Math.min(buy, prices[i]); // minimize the buying value
        }
        return maxProfit;
    }
}