class Solution
{

    public String encode(List<String> strs)
    {
        if (strs==null) return null;
        String en="";
        
        for (String str:strs)
        {en +=str.length()+"#"+str;}//store length before string so spaces/symbols inside don't break split
        
        return en;
    }

    public List<String> decode(String str)
    {
        if (str==null) return null;
        
        List<String> de=new ArrayList<>();
        if (str.isEmpty()) return de;//empty list []
        
        int i=0;
        while (i<str.length())
        {
            int j=i;
            while (str.charAt(j)!='#') j++;//find where the length digits end
            
            int len=Integer.parseInt(str.substring(i,j));
            de.add(str.substring(j+1,j+1+len));//grab exact characters regardless of spaces
            i=j+1+len;//jump to start of next length
        }
        
        return de;
    }
}
