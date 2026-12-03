class Solution {
    public int maxProfit(int[] prices) {

        int profit = 0; 
        int minCost = 0;

        for(int i = prices.length - 1; i >= 0; i--){
            if(prices[i] >= profit){
                profit = prices[i];
            }
            else{
                minCost = Math.max(profit - prices[i], minCost);
            }

        }
        return minCost;
        
    }
}