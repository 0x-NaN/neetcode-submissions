class Solution
{
    public boolean isValidSudoku(char[][] board)
    {
        Set<String> seen=new HashSet<>();
        for(int i=0;i<9;++i)
        {
            for(int j=0;j<9;++j)
            {
                char c=board[i][j];
                if(c !='.')
                {if(!seen.add(c+"R"+i) || !seen.add(c+"C"+j) || !seen.add(c+"B"+i/3+j/3)) return false;}
            }
        }
        return true;
    }
}


/*
    The Brute Force: Iterate through every row, check duplicates, then column, then every 3x3 box...
    Time: O(1) (boarc is fixed 9x9), Space: O(1)


    The Bottleneck: Requires 3 separate passes over the board with iteration and complex boundary checks for 3x3
    
    The Key Observation: Validate all 3 conditions in a single pass by storing unique composite string 
    (e.g., "5R1", "5C2", "5B00") in HashSet. 
    
    If add() returns false, then duplicate exists.
*/