class Solution {
    public int maxProfit(int[] prices)
    {
        int bp=prices[0], profit = 0,maxprofit = 0;

        for(int i = 1; i < prices.length; i++)  
        {
            if(prices[i] < bp)
            {
                bp = prices[i]; 
            }
            profit = prices[i] - bp;
            if(maxprofit < profit)
            {
                maxprofit = profit;
            }
        }
      return maxprofit;  
    }  
}
