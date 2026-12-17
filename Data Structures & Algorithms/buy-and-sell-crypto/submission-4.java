class Solution {
    public int maxProfit(int[] prices) {
        int l =0,min = Integer.MAX_VALUE;
        int profit =0;
        for(int i=0;i<prices.length;i++)
        {
            min = Math.min(prices[i],min);
            profit = Math.max(profit,prices[i]-min);
        }
        return profit;
    }
}
