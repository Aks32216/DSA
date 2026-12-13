package BinarySearch;

import java.util.Arrays;

class Solution {
    public int findMin(int[] nums) {
        Arrays.sort(nums);
        return nums[0];
    }
}

class Solution {
    public int findMin(int[] nums) {
        int minVal=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;++i){
            minVal=Math.min(nums[i],minVal);
        }
        return minVal;
    }
}

class Solution {
    public int findMin(int[] nums) {
        int start=0;
        int end=nums.length-1;
        while(start<end){
            int mid=start+(end-start)/2;
            if(nums[mid]>nums[end]){
                start=mid+1;
            } else {
                end=mid;
            }
        }
        return nums[start];
    }
}
