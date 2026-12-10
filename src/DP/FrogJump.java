package DP;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {

    private boolean solve(int idx,int lastJump,int[] stones,Map<Integer,Integer> mp,int[][] dp){
        if(idx==stones.length-1){
            return true;
        }
        if(idx>=stones.length){
            return false;
        }
        if(dp[idx][lastJump]!=-1){
            return dp[idx][lastJump]==1;
        }
        boolean result=false;
        if(lastJump-1>0 && mp.containsKey(stones[idx]+lastJump-1)){
            result=result || solve(mp.get(stones[idx]+lastJump-1),lastJump-1,stones,mp,dp);
        }
        if(mp.containsKey(stones[idx]+lastJump)){
            result=result || solve(mp.get(stones[idx]+lastJump),lastJump,stones,mp,dp);
        }
        if(mp.containsKey(stones[idx]+lastJump+1)){
            result=result || solve(mp.get(stones[idx]+lastJump+1),lastJump+1,stones,mp,dp);
        }
        dp[idx][lastJump]=result==true ? 1 : 0;
        return result;
    }

    public boolean canCross(int[] stones) {
        if(stones[1]!=1){
            return false;
        }
        Map<Integer,Integer> mp=new HashMap<>();
        int maxElem=0;
        int n=stones.length;
        for(int i=0;i<n;++i){
            mp.put(stones[i],i);
            maxElem=Math.max(maxElem,stones[i]);
        }
        int[][] dp=new int[n+1][n+1];
        for(int[] arr:dp){
            Arrays.fill(arr,-1);
        }
        mp.pu
        return solve(1,1,stones,mp,dp);
    }
}