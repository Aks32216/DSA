package BinaryTree;

import javax.swing.tree.TreeNode;
import java.util.HashMap;
import java.util.Map;

class Solution {

    private int totalCount=0;

    private void findTotalTargetSum(TreeNode root, int targetSum, long runningSum, Map<Long,Long> sumCount){
        if(root==null){
            return;
        }
        runningSum+=root.val;
        if(sumCount.containsKey(runningSum-targetSum)){
            totalCount+=sumCount.get(runningSum-targetSum);
        }
        sumCount.put(runningSum,sumCount.getOrDefault(runningSum,0L)+1L);
        findTotalTargetSum(root.left,targetSum,runningSum,sumCount);
        findTotalTargetSum(root.right,targetSum,runningSum,sumCount);
        sumCount.put(runningSum,sumCount.get(runningSum)-1);
    }

    public int pathSum(TreeNode root, int targetSum) {
        Map<Long,Long> sumCount=new HashMap<>();
        long runningSum=0;
        sumCount.put(0L,1L);
        findTotalTargetSum(root,targetSum,runningSum,sumCount);
        return totalCount;
    }
}