class Solution {
    public int maxProfit(int[] prices) {
        int minpric=prices[0];
        int n=prices.length;
        int maxd=0;
        for(int i=0;i<n;i++){
            minpric=Math.min(minpric,prices[i]);
            int diff=prices[i]-minpric;
            maxd=Math.max(diff,maxd);
        }
        return maxd;
    }
}