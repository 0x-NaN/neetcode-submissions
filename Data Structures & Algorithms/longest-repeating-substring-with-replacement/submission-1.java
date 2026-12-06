class Solution
{
    public int characterReplacement(String s,int k)
    {
        HashMap<Character,Integer> map=new HashMap<>();
        char ch[]=s.toCharArray();
        int l=0;
        int maxF=0;
        int maxL=0;

        for(int r=0;r<ch.length;r++)
        {
            char c=ch[r];
            map.put(c,map.getOrDefault(c,0)+1);
            maxF=Math.max(maxF,map.get(c));

            if((r-l+1)-maxF>k)
            {
                char lc=ch[l];
                map.put(lc,map.get(lc)-1);
                l++;
            }

            maxL=Math.max(maxL,r-l+1);
        }

        return maxL;
    }
}


/*
    Tradeoffs: HashMap vs. Integer Array
    HashMap:
    Pros: Dynamic sizing, works for any character set (Unicode).
    Cons: Higher constant overhead due to object creation and hashing.

    Integer Array (int[26]):
    Pros: Direct indexing, faster execution, minimal memory footprint.
    Cons: Hardcoded to specific character sets (e.g., 26 for uppercase English).

    3-Line Rule: Longest Repeating Character Replacement
    1. The Brute Force: Check every possible substring and count the most frequent character to see if replacements <= k. 
        Time: O(N^3), Space: O(1).
    2. The Bottleneck: Recalculating frequencies for overlapping substrings is highly redundant.
    3. The Key Observation: Use a sliding window. The window is valid if (Window Size - Max Frequency <= k). 
    Track max frequency dynamically; if invalid, shrink the window from the left. Time: O(N), Space: O(1).
*/