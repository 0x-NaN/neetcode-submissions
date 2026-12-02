class Solution
{
    public int[] twoSum(int[] numbers, int target)
    {
        int left=0,right=numbers.length-1;
        while(left<right)
        {
            int sum=numbers[left]+numbers[right];
            if(sum==target)
                return new int[]{left+1,right+1};
            else if(sum>target)
                right--;
            else
                left++;
        }
        return new int[]{-1,-1};
    }
}
/*
    Tradeoffs: HashMap vs. Two Pointers
    HashMap (Unsorted Array):
    Pros: Works on unsorted arrays, O(N) time.
    Cons: O(N) space complexity to store elements.

    Two Pointers (Sorted Array):
    Pros: O(1) space complexity, takes advantage of the sorted property.
    Cons: Only works if the input array is already sorted.

    3-Line Rule: Two Sum II
    1. The Brute Force: Check every possible pair using nested loops. Time: O(N^2), Space: O(1).
    2. The Bottleneck: Nested loops result in quadratic time complexity, which is too slow for large inputs.
    3. The Key Observation: Since the array is sorted, use two pointers at the ends. 
    If the sum is too large, decrement the right pointer; if too small, increment the left pointer. Time: O(N), Space: O(1).
*/