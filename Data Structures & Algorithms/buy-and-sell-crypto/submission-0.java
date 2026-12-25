class Solution {
    public int maxProfit(int[] prices) {
        int min = prices[0], ans = 0;
        for(int i = 1; i < prices.length; i++){
            if(min > prices[i]){
                min = prices[i];
            }
            ans = Math.max(prices[i] - min,ans);
        }
        return ans;
    }
}
