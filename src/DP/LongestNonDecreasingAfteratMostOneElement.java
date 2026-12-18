package DP;

class Solution {

    private int solve(int idx,int count,int prev,int[] nums){
        if(idx==nums.length){
            return 0;
        }
        int first=0;
        int second=0;
        if(nums[idx]>=prev){
            first=1+solve(idx+1,count,nums[idx],nums);
        }
        if(count==0){
            second=1+solve(idx+1,count+1,prev,nums);
        }
        int third=solve(idx+1,0,Integer.MIN_VALUE,nums);
        return Math.max(first,Math.max(second,third));
    }

    public int longestSubarray(int[] nums) {
        return solve(0,0,Integer.MIN_VALUE,nums);
    }
}