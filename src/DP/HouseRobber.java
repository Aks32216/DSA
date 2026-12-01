package DP;

import java.util.Arrays;

class Solution {

    private int solve(int idx,int[] nums,int[] dp){
        if(idx==0){
            return nums[0];
        }
        if(idx==1){
            return Math.max(nums[0],nums[1]);
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        int choice1=nums[idx]+solve(idx-2,nums,dp);
        int choice2=solve(idx-1,nums,dp);
        return dp[idx]=Math.max(choice2,choice1);
    }

    public int rob(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n];
        Arrays.fill(dp,-1);
        return solve(n-1,nums,dp);
    }
}


class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        if(n==2){
            return Math.max(nums[0],nums[1]);
        }
        int[] dp=new int[n];
        dp[0]=nums[0];
        dp[1]=Math.max(nums[0],nums[1]);
        for(int i=2;i<n;++i){
            dp[i]=Math.max(nums[i]+dp[i-2],dp[i-1]);
        }
        return dp[n-1];
    }
}

class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];

        int prev2 = nums[0];
        int prev1 = Math.max(nums[0], nums[1]);

        for (int i = 2; i < n; i++) {
            int current = Math.max(prev1, nums[i] + prev2);
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}
