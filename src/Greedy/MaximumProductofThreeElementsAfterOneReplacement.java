package Greedy;

import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length-1;
        long first=Math.abs((long)nums[0]*(long)nums[n]);
        long second=Math.abs((long)nums[0]*(long)nums[1]);
        long third=Math.abs((long)nums[n]*(long)nums[n-1]);
        long res=Math.max(first,Math.max(second,third));
        return res*100000;
    }
}
