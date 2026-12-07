class Solution
{
    public boolean checkInclusion(String s1,String s2)
    {
        if(s1.length()>s2.length())return false;
        
        HashMap<Character,Integer> map=new HashMap<>();

        for(char c:s1.toCharArray())
        {map.put(c,map.getOrDefault(c,0)+1);}
        
        HashMap<Character,Integer> window=new HashMap<>();
        
        for(int i=0;i<s2.length();i++)
        {
            char c=s2.charAt(i);
            window.put(c,window.getOrDefault(c,0)+1);
            if(i>=s1.length())
            {
                char lc=s2.charAt(i-s1.length());
                if(window.get(lc)==1)window.remove(lc);
                else window.put(lc,window.get(lc)-1);
            }
            if(map.equals(window))return true;
        }
        return false;
    }
}    

/*
    Tradeoffs: HashMap vs. Integer Array
    HashMap:
    Pros: Dynamic sizing, works for any character set.
    Cons: Higher constant overhead due to object creation and hashing.

    Integer Array:
    Pros: Direct indexing, faster execution, minimal memory footprint.
    Cons: Hardcoded to specific character sets.

    3-Line Rule: Permutation in String
    1. The Brute Force: Generate all permutations of s1 and check if any is a substring of s2. Time: O(N * M!), Space: O(M).
    2. The Bottleneck: Generating permutations is factorially slow and completely unnecessary.
    3. The Key Observation: A permutation is just an anagram. 
    Use a fixed-size sliding window of length s1 on s2. Track character frequencies using a HashMap;
    if the frequency map of the window equals the frequency map of s1, a permutation exists. Time: O(N), Space: O(1).
*/