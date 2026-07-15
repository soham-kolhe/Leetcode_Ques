class Solution {
    public int maxProfit(int[] prices) {
        int cp = Integer.MAX_VALUE;
        int maxprofit = 0;
        for(int i=0;i<prices.length;i++){
            if(prices[i] < cp){
                cp = prices[i];
            } else {
                int profit = prices[i] - cp;
                maxprofit = Math.max(profit,maxprofit);
            }
        }
        return maxprofit;
    }
}