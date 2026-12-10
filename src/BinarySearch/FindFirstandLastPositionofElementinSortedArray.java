package BinarySearch;

class Solution {
    public int[] searchRange(int[] nums, int target) {
        int minIdx=Integer.MAX_VALUE;
        int maxIdx=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;++i){
            if(nums[i]==target){
                minIdx=Math.min(minIdx,i);
                maxIdx=Math.max(maxIdx,i);
            }
        }
        minIdx=minIdx==Integer.MAX_VALUE ? -1 : minIdx;
        maxIdx=maxIdx==Integer.MIN_VALUE ? -1 : maxIdx;
        return new int[]{minIdx,maxIdx};
    }
}

class Solution {

    private int binarySearchLeft(int[] nums,int target){
        int start=0;
        int end=nums.length-1;
        int res=-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]==target){
                res=mid;
                end=mid-1;
            } else if(nums[mid]<target){
                start=mid+1;
            } else {
                end=mid-1;
            }
        }
        return res;
    }

    private int binarySearchRight(int[] nums,int target){
        int start=0;
        int end=nums.length-1;
        int res=-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]==target){
                res=mid;
                start=mid+1;
            } else if(nums[mid]<target){
                start=mid+1;
            } else {
                end=mid-1;
            }
        }
        return res;
    }

    public int[] searchRange(int[] nums, int target) {
        int leftPosition=binarySearchLeft(nums,target);
        int rightPosition=binarySearchRight(nums,target);
        return new int[]{leftPosition,rightPosition};
    }
}
