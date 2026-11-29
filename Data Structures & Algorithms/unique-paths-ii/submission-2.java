class Solution {
    public int uniquePathsWithObstacles(int[][] a) {
        int i,j,n = a.length, m = a[0].length;
        if(a[n-1][m-1] == 1 || a[0][0] == 1)return 0;
        int[][] dp = new int[n][m];
        for(i=0;i<n;i++) {
            if(a[i][0] != 0) break;
            else dp[i][0] = 1;
        }
        for(i=0;i<m;i++) {
            if(a[0][i] != 0) break;
            else dp[0][i] = 1;
        }
        for(i=1;i<n;i++) {
            for(j=1;j<m;j++) {
                if(a[i][j] == 1) {
                    dp[i][j] = 0;
                    continue;
                }
                dp[i][j] = dp[i][j-1] + dp[i-1][j];
            }
        }
        return dp[n-1][m-1];
    }
}