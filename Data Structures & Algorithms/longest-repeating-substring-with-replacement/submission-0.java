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
