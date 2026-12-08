package DP;

import java.util.Arrays;

class Solution {

    private int solve(int idx,String s){
        if(idx==s.length()){
            return 1;
        }
        if(s.charAt(idx)=='0'){
            return 0;
        }
        int one=solve(idx+1,s);
        int two=0;
        if(idx+1<s.length()){
            int num=(s.charAt(idx)-'0')*10+(s.charAt(idx+1)-'0');
            if(num>=1 && num<=26){
                two=solve(idx+2,s);
            }
        }
        return one+two;
    }

    public int numDecodings(String s) {
        return solve(0,s);
    }
}

class Solution {

    private int solve(int idx,String s,int[] dp){
        if(idx==s.length()){
            return 1;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        if(s.charAt(idx)=='0'){
            return 0;
        }
        int one=solve(idx+1,s,dp);
        int two=0;
        if(idx+1<s.length()){
            int num=(s.charAt(idx)-'0')*10+(s.charAt(idx+1)-'0');
            if(num>=1 && num<=26){
                two=solve(idx+2,s,dp);
            }
        }
        return dp[idx]=one+two;
    }

    public int numDecodings(String s) {
        int[] dp=new int[s.length()+1];
        Arrays.fill(dp,-1);
        return solve(0,s,dp);
    }
}
