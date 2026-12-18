package BinarySearch;

class Solution {

    private boolean isPossible(int eatingRate,int h,int[] piles){
        int totalHours=0;
        for(int pile:piles){

            int curTotalHour = (int) Math.ceil((double) pile / eatingRate);
            totalHours+=curTotalHour;
            if(totalHours>h){
                return false;
            }
        }
        return totalHours<=h;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        if(h<n){
            return -1;
        }
        int start=1;
        int end=0;
        int res=-1;
        for(int pile:piles){
            end=Math.max(end,pile);
        }
        while(start<=end){
            int mid=start+(end-start)/2;
            if(isPossible(mid,h,piles)){
                res=mid;
                end=mid-1;
            } else {
                start=mid+1;
            }
        }
        return res;
    }
}
