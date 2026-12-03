package DP;

import java.util.Arrays;

class Solution {

    private int solve(int n,int[] dp){
        if(n==1){
            return 1;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        int maxProduct=1;
        for(int i=1;i<n;++i){
            int curSplit=i*solve(n-i,dp);
            int curNoSplit=i*(n-i);
            maxProduct=Math.max(maxProduct,Math.max(curSplit,curNoSplit));
        }
        return dp[n]=maxProduct;
    }

    public int integerBreak(int n) {
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        return solve(n,dp);
    }
}

class Solution {
    public int integerBreak(int n) {
        int[] dp=new int[n+1];
        Arrays.fill(dp,1);
        dp[0]=0;
        dp[1]=1;
        for(int i=2;i<=n;++i){
            int maxProduct=1;
            for(int j=1;j<i;++j){
                int curSplit=j*dp[i-j];
                int curNoSplit=j*(i-j);
                maxProduct=Math.max(maxProduct,Math.max(curSplit,curNoSplit));
            }
            dp[i]=maxProduct;
        }
        return dp[n];
    }
}
