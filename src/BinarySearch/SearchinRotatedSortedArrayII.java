package BinarySearch;

class Solution {
    public boolean search(int[] nums, int target) {
        for(int i=0;i<nums.length;++i){
            if(nums[i]==target){
                return i;
            }
        }
        return -1;
    }
}


class Solution {
    public boolean search(int[] nums, int target) {
        int start=0;
        int end=nums.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]==target){
                return true;
            } else if(nums[start]==nums[mid] && nums[mid]==nums[end]){
                start++;
                end--;
            } else if(nums[mid]>=nums[start]){
                if(target>=nums[start] && target<nums[mid]){
                    end=mid-1;
                } else {
                    start=mid+1;
                }
            } else {
                if(target>nums[mid] && target<=nums[end]){
                    start=mid+1;
                } else {
                    end=mid-1;
                }
            }
        }
        return false;
    }
}

