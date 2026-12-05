public class Solution
{
    public int trap(int[] height)
    {
        if(height==null||height.length<3)return 0;
        int l=0,r=height.length-1,maxL=0,maxR=0,total=0;

        while(l<r)
        {
            if(height[l]<height[r])
            {
                if(height[l]>=maxL) maxL=height[l];
                else total+=maxL-height[l];
                l++;
            }
            else
            {
                if(height[r]>=maxR) maxR=height[r];
                else total+=maxR-height[r];
                r--;
            }
        }
        return total;
    }
}



/*
    Tradeoffs: DP Arrays vs. Two Pointers
    DP Arrays (Prefix/Suffix Max):
    Pros: Intuitive, pre-calculates exact max left and max right for every index.
    Cons: O(N) space complexity to store the two auxiliary arrays.

    Two Pointers (Optimal):
    Pros: O(1) space complexity. Calculates water on the fly by moving the pointer with the smaller height.
    Cons: Slightly harder to visualize the pointer movement logic initially.

    3-Line Rule: Trapping Rain Water
    1. The Brute Force: For each bar, iterate left and right to find the maximum heights. Time: O(N^2), Space: O(1).
    2. The Bottleneck: Recalculating the maximum left and right boundaries for every single index is redundant.
    3. The Key Observation: Water at index i is min(maxLeft, maxRight) - height[i]. 
    Use two pointers to track maxLeft and maxRight dynamically, processing the side with the smaller height 
    to guarantee the water level is bounded correctly in a single pass. Time: O(N), Space: O(1).
*/