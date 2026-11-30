class Solution {
    public int lastStoneWeightII(int[] stones) {
        int i,j, sum = 0, n = stones.length;
        for(i=0;i<n;i++) {
            sum += stones[i];
        }
        int s = (sum)/2;
        boolean[][] dp = new boolean[n+1][s+1];
        for(i=0;i<=n;i++) {
            dp[i][0] = true;
        }
        for(i=0;i<n;i++) {
            for(j=1;j<=s;j++) {
                dp[i+1][j] = dp[i][j];
                if(j-stones[i] >= 0) {
                    dp[i+1][j] |= dp[i][j-stones[i]];
                }
            }
        }
        int x = s;
        i = s;
        for(j=0;j<=s;j++) {
            System.out.print(dp[n][j] + " ");
        }
        while(i>=0 && !dp[n][i]) {
            i--;
        }
        return sum - 2*i;
    }
}