class Solution
{
    public List<List<Integer>> threeSum(int[] nums)
    {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++)
        {
            if(i>0 && nums[i]==nums[i-1]) continue;
            int l=i+1,r=nums.length-1;
            while(l<r)
            {
                int sum=nums[i]+nums[l]+nums[r];
                if(sum==0)
                {
                    res.add(Arrays.asList(nums[i],nums[l],nums[r]));
                    while(l<r && nums[l]==nums[l+1]) l++;
                    while(l<r && nums[r]==nums[r-1]) r--;
                    l++;
                    r--;
                }
                else if(sum<0) l++;
                else r--;
            }
        }
        return res;
    }
}
/*
    Tradeoffs: HashSet vs. Sorting + Two Pointers
    HashSet:
    Pros: Avoids sorting.
    Cons: O(N^2) space in worst case to store unique triplets, complex duplicate handling.

    Sorting + Two Pointers:
    Pros: O(1) auxiliary space (ignoring output), easy duplicate skipping.
    Cons: O(N log N) time for sorting.

    3-Line Rule: 3Sum
    1. The Brute Force: Check every triplet using 3 nested loops. Time: O(N^3), Space: O(1).
    2. The Bottleneck: Cubic time complexity is too slow, and handling duplicate triplets is messy.
    3. The Key Observation: Sort the array to group duplicates. Fix one number, 
    then use the Two Sum II two-pointer approach for the remaining two. Skip duplicates by checking adjacent elements. 
    Time: O(N^2), Space: O(1).
*/