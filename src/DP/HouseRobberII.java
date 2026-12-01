package DP;

import java.util.List;

class Solution {

    private int houseRob(int start,int end,int[] nums){
        int n=end-start+1;
        int[] dp=new int[n];
        int prev2=nums[start];
        int prev1=Math.max(nums[start],nums[start+1]);
        for(int i=start+2;i<=end;++i){
            int current=Math.max(nums[i]+prev2,prev1);
            prev2=prev1;
            prev1=current;
        }
        return prev1;

    }

    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        if(n==2){
            return Math.max(nums[0],nums[1]);
        }
        int first=houseRob(0,n-2,nums);
        int second=houseRob(1,n-1,nums);
        return Math.max(first,second);
    }
}
