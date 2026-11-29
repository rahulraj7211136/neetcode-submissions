class Solution {
    int[] dp;
    private int solve(int i, int[] arr, int n) {
        if(i>=n)return 0;
        if(dp[i] != Integer.MIN_VALUE) return dp[i];
        int sum = 0, ans = Integer.MIN_VALUE;
        for(int j=0;j<3;j++) {
            if(i+j >= n)continue;
            sum += arr[i+j];
            ans = Math.max(ans, sum - solve(i+j+1, arr, n));
        }
        return dp[i] = ans;
    }
    public String stoneGameIII(int[] stoneValue) {
        int i,j, n = stoneValue.length;
        dp = new int[n];
        Arrays.fill(dp, Integer.MIN_VALUE);
        int diff = solve(0,stoneValue,n);
        if(diff > 0) return "Alice";
        if(diff < 0) return "Bob";
        return "Tie";
    }
}