package DP;

import java.util.Arrays;

class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs,(a,b)->Integer.compare(a[1],b[1]));
        int n=pairs.length;
        int[] dp=new int[n];
        Arrays.fill(dp,1);
        int maxLength=1;
        for(int i=1;i<n;++i){
            for(int j=0;j<i;++j){
                if(pairs[j][1]<pairs[i][0]){
                    dp[i]=Math.max(dp[i],dp[j]+1);
                }
            }
            maxLength=Math.max(maxLength,dp[i]);
        }
        return maxLength;
    }
}

class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs,(a,b)->Integer.compare(a[1],b[1]));
        int n=pairs.length;
        int count=1;
        int last=pairs[0][1];
        for(int i=1;i<n;++i){
            if(pairs[i][0]>last){
                count++;
                last=pairs[i][1];
            }
        }
        return count;
    }
}
