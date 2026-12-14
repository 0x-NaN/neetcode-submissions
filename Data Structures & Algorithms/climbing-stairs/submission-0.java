/*
    1= 1      [total 1]
    2= 1+1, 2 [total 2]
    3= 1+1+1, 1+2, 2+1 [total 3]
    4= 1+1+1+1, 2+2, 1+1+2, 1+2+1, 2+1+1  [total 5]
    so basically out answers don't need to be counted in a loop they come through following Fibonacci sequencing

    1,2,3,5,8....
*/


class Solution
{
    public int climbStairs(int n)
    {
        if (n<=2) return n;

        int a=1;
        int b=2;

        for (int i=3;i<=n;i++)
        {
            int current=a+b;
            a=b;
            b=current;
        }

        return b;
    }
}