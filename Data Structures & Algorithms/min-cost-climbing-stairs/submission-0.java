class Solution 
{
    public int minCostClimbingStairs(int[] cost) 
    {
        int downOne=0; // 1step
        int downTwo=0; // 2step
        
        for (int i=2;i<=cost.length;i++) 
        {
            int curr=Math.min(downOne+cost[i-1], downTwo+cost[i-2]);
            downTwo=downOne;
            downOne=curr;
        }
        
        return downOne;
    }
}
