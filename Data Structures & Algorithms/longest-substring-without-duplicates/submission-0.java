class Solution
{
    public int lengthOfLongestSubstring(String s)
    {
        HashMap<Character,Integer> map=new HashMap<>();
        char ch[]=s.toCharArray();
        int maxLen=0;
        int left=0;

        for(int right=0;right<ch.length;right++)
        {
            char c=ch[right];
            if(map.containsKey(c))
            {
                left=Math.max(left,map.get(c)+1);
            }
            map.put(c,right);
            maxLen=Math.max(maxLen,right-left+1);
        }

        return maxLen;
    }
}

// so not just frequency, also hashmap for location