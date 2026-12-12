package DP;

import java.util.Arrays;
import java.util.PriorityQueue;

class Solution {

    private int solve(int idx,int k,int[] nums){
        if(idx==nums.length-1){
            return 0;
        }
        int curMaxSum=Integer.MIN_VALUE;
        for(int i=idx+1;i<Math.min(nums.length,idx+k+1);++i){
            int curSum=nums[i]+solve(i,k,nums);
            curMaxSum=Math.max(curSum,curMaxSum);
        }
        return curMaxSum;
    }

    public int maxResult(int[] nums, int k) {
        int curSum=nums[0];
        return solve(0,k,nums) + nums[0];
    }
}

class Solution {
    private int solve(int idx,int k,int[] nums,int[] dp){
        if(idx==nums.length-1){
            return 0;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        int curMaxSum=Integer.MIN_VALUE;
        for(int i=idx+1;i<Math.min(nums.length,idx+k+1);++i){
            int curSum=nums[i]+solve(i,k,nums,dp);
            curMaxSum=Math.max(curSum,curMaxSum);
        }
        return dp[idx]=curMaxSum;
    }

    public int maxResult(int[] nums, int k) {
        int curSum=nums[0];
        int n=nums.length;
        int[] dp=new int[n];
        Arrays.fill(dp,-1);
        return solve(0,k,nums,dp) + nums[0];
    }
}


class Solution {

    class Pair{
        int first;
        int second;

        Pair(int first,int second){
            this.first=first;
            this.second=second;
        }
    }

    private int solve(int idx,int k,int[] nums,int[] dp){
        if(idx==nums.length-1){
            return 0;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->Integer.compare(b.first,a.first));
        for(int i=idx+1;i<Math.min(nums.length,idx+k+1);++i){
            pq.offer(new Pair(nums[i],i));
        }
        Pair top=pq.poll();
        return dp[idx]=top.first+solve(top.second,k,nums,dp);
    }

    public int maxResult(int[] nums, int k) {
        int curSum=nums[0];
        int n=nums.length;
        int[] dp=new int[n];
        Arrays.fill(dp,-1);
        return solve(0,k,nums,dp) + nums[0];
    }
}
