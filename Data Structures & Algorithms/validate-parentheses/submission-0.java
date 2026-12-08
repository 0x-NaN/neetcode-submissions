class Solution
{
    public boolean isValid(String s)
    {
        char[] stack=new char[s.length()];
        int top=-1;

        for(int i=0;i<stack.length;i++)//string to char stack
        {
            char ch=s.charAt(i);

            if(ch=='(') stack[++top]=')';
            else if(ch=='{') stack[++top]='}';
            else if(ch=='[') stack[++top]=']';
            else
            {
                if(top==-1 || stack[top--] !=ch)
                    return false;
            }
        }
        return (top==-1);
    }
}