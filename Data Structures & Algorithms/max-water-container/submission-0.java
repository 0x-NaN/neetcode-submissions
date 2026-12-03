class Solution
{
    public int maxArea(int[] heights)
    {
        int l=0;
        int r=heights.length-1;

        int maxArea=0;

        while(l<r)
        {
            int hl=heights[l];
            int hr=heights[r];

            int minh=Math.min(hl,hr);

            maxArea=Math.max(maxArea,((r-l)*minh));
            
            if(hl<hr) l++;
            else r--;
        }

        return maxArea;
    }
}
