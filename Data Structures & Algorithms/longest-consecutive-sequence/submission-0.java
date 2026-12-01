class Solution
{
    public int longestConsecutive(int[] nums)
    {
        Set<Integer> set=new HashSet<>();
        for(int i:nums)
        {set.add(i);}

        int longestStreak=0;

        for(int i:set)
        {
            if(!set.contains(i-1))
            {
                int currentNum=i;
                int currentStreak=1;

                while(set.contains(currentNum+1))
                {
                    currentNum+=1;
                    currentStreak+=1;
                }

                longestStreak=Math.max(longestStreak,currentStreak);
            }
        }

        return longestStreak;
    }
    /*
    Sorting vs. HashSet
    Sorting (Arrays.sort):
    Pros: Simple logic, just iterate and count.
    Cons: O(n log n) time complexity, violates the strict O(n) constraint.

    HashSet (O(n) Approach):
    Pros: O(1) lookups allow checking for sequence neighbors without sorting.
    Cons: O(n) space complexity to store the elements.


    The Brute Force: Sort the array and iterate to count consecutive elements. Time: O(n log n), Space: O(1) or O(n).
    The Bottleneck: Sorting takes O(n log n), violating the strict O(n) time constraint.
    The Key Observation: Use a HashSet for O(1) lookups. To achieve O(n) time, only start counting a sequence if 'num - 1' is 
    not in  the set (meaning 'num' is the true start), preventing redundant checks.
    */
}