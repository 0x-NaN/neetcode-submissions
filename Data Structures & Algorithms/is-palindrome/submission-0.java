class Solution
{
    public boolean isPalindrome(String s)
    {
        int l=0,r=s.length()-1;
        while(l<r)
        {
            char chl=s.charAt(l);
            char chr=s.charAt(r);
            if(!Character.isLetterOrDigit(chl))
                l++;
            else if(!Character.isLetterOrDigit(chr))
                r--;
            else
            {
                if(Character.toUpperCase(chl)!=Character.toUpperCase(chr))
                    return false;
                l++;
                r--;
            }
        }
        return true;
    }
    /*
    Tradeoffs: Reverse String vs. Two Pointers
    Reverse String (StringBuilder):
    Pros: Simple logic, just filter and reverse.
    Cons: O(N) space complexity to store the new string.

    Two Pointers (O(1) Space):
    Pros: In-place comparison, no extra memory used.
    Cons: Requires careful pointer management to skip non-alphanumeric chars.

    3-Line Rule: Valid Palindrome
    1. The Brute Force: Filter the string, reverse it, and compare. Time: O(N), Space: O(N).
    2. The Bottleneck: Creating a new filtered/reversed string uses extra memory.
    3. The Key Observation: Use two pointers from both ends moving inward. Skip non-alphanumeric characters and 
    compare in-place, achieving O(1) space.
    */
}