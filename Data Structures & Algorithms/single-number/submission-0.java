class Solution
{
    public int singleNumber(int[] nums)
    {
        int result=0;    
        // Duplicate numbers cancel each other out
        
        for (int num:nums)
        {result ^=num;}
        
        return result;
    }
}
