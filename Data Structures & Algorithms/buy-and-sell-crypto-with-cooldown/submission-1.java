class Solution {
    int[][] dp;
    private int solve(int i, int taken, int[] a, int n) {
        if(i>=n) return 0;
        if(dp[taken][i] != -1) return dp[taken][i];
        if(taken == 0) {
            int take = solve(i+1, 1, a, n) - a[i];
            int noTake = solve(i+1, 0, a, n);
            return dp[taken][i] = Math.max(take, noTake);
        } else {
            int sell = solve(i+2, 0, a, n) + a[i];
            int noSell = solve(i+1, 1, a, n);
            return dp[taken][i] = Math.max(sell, noSell);
        }
    }
    public int maxProfit(int[] prices) {
        int i,j,n = prices.length;
        dp = new int[2][n];
        Arrays.fill(dp[0], -1);
        Arrays.fill(dp[1], -1);
        return solve(0,0,prices,n);
    }
}
