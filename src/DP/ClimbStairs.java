package DP;

class Solution {
    public int climbStairs(int n) {
        if(n<=2){
            return n;
        }
        return climbStairs(n-1)+climbStairs(n-2);
    }
}

class Solution {
    public int climbStairs(int n) {
        if(n<=2){
            return n;
        }
        int first=1;
        int second=2;
        int third;
        for(int i=3;i<=n;++i){
            third=first+second;
            first=second;
            second=third;
        }
        return second;
    }
}
