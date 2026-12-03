package DP;

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int deleteAndEarn(int[] nums) {
        Map<Integer,Integer> mp=new HashMap<>();
        int maxNum=Integer.MIN_VALUE;
        for(int num:nums){
            maxNum=Math.max(maxNum,num);
            mp.put(num,mp.getOrDefault(num,0)+1);
        }
        int[] dp=new int[maxNum+1];
        dp[0]=0;
        dp[1]=mp.getOrDefault(1,0);
        for(int i=2;i<=maxNum;++i){
            int curFreq=mp.getOrDefault(i,0);
            int totalPoints=curFreq*i;
            dp[i]=Math.max(totalPoints+dp[i-2],dp[i-1]);
        }
        return dp[maxNum];
    }
}
