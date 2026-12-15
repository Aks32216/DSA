package DP;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;

class Solution {
    public int maxResult(int[] nums, int k) {
        int n = nums.length;
        int[] dp = new int[n];
        dp[0] = nums[0];

        for (int i = 1; i < n; i++) {
            // Find the max dp value in the window [i-k, i-1]
            int maxPrev = Integer.MIN_VALUE;
            for (int j = Math.max(0, i - k); j < i; j++) {
                maxPrev = Math.max(maxPrev, dp[j]);
            }
            dp[i] = nums[i] + maxPrev;
        }

        return dp[n - 1];
    }
}

class Solution{
    public int maxResult(int[] nums, int k){
        int n=nums.length;
        int[] dp=new int[n];
        dp[0]=nums[0];

        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->b[0]-a[0]);
        pq.offer(new int[]{dp[0],0});

        for(int i=1;i<n;++i){
            while(pq.peek()[1]<i-k){
                pq.poll();
            }
            dp[i]=nums[i]+pq.peek()[0];
            pq.offer(new int[]{dp[i],i});
        }
        return dp[n-1];
    }
}

class Solution{
    public int maxResult(int[] nums,int k){
        int n=nums.length;
        int[] dp=new int[n];

        dp[0]=nums[0];

        Deque<Integer> dq=new ArrayDeque<>();
        dq.offerLast(0);
        for(int i=1;i<n;++i){
            while(!dq.isEmpty() && dq.getFirst()<i-k){
                dq.pollFirst();
            }
            dp[i]=nums[i]+dp[dq.getFirst()];
            while(!dq.isEmpty() && dp[dq.getLast()]<=dp[i]){
                dq.pollLast();
            }
            dq.offerLast(i);
        }
        return dp[n-1];
    }
}