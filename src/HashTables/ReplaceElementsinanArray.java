package HashTables;

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;++i){
            mp.put(nums[i],i);
        }
        for(int[] operation:operations){
            int from=operation[0];
            int to=operation[1];
            int fromIdx=mp.get(from);
            nums[fromIdx]=to;
            mp.put(to,fromIdx);
        }
        return nums;
    }
}
