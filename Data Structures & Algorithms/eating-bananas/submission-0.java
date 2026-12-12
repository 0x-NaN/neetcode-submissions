class Solution
{
    public int minEatingSpeed(int[] piles, int h)
    {
        int l=1;
        int r=0;
        for (int i=0;i<piles.length;i++)
        {
            if (piles[i]>r)
                r=piles[i];
        }

        while (l<r)
        {
            int m=l+(r-l)/2;
            long hours=0;

            for (int i=0;i<piles.length;i++)
            {
                hours +=(piles[i]+m-1)/m;
            }

            if (hours <= h) r=m;
            else l=m+1;
        }

        return l;
    }
}
