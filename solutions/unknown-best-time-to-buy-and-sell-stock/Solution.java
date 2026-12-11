1class Solution {
2    public int maxProfit(int[] prices)
3    {
4        int bp=prices[0], profit = 0,maxprofit = 0;
5
6        for(int i = 1; i < prices.length; i++)  
7        {
8            if(prices[i] < bp)
9            {
10                bp = prices[i]; 
11            }
12            profit = prices[i] - bp;
13            if(maxprofit < profit)
14            {
15                maxprofit = profit;
16            }
17        }
18      return maxprofit;  
19    }  
20}