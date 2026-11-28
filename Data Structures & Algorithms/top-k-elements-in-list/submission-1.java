class Solution
{
    public int[] topKFrequent(int[] nums, int k)
    {
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int x:nums)
        {
            map.put(x,map.getOrDefault(x,0)+1);
        }

        //heavy lifting ovver, now the sorting

        PriorityQueue<Integer> maxHeap=new PriorityQueue<>((a,b)->map.get(b)-map.get(a));//subtraction for sorting
        maxHeap.addAll(map.keySet());
        
        int[] res=new int[k];
        for(int i=0;i<k;i++)
            res[i]=maxHeap.poll();//pop the sorted key so highest first, k to dictate how many of these
        
        return res;

    }
}
