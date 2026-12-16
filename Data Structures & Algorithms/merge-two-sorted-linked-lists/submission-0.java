class Solution
{
    public ListNode mergeTwoLists(ListNode list1, ListNode list2)
    {
        ListNode dummy=new ListNode(0);
        ListNode tail=dummy;//instead of comparing b/w list1 or 2 to find the first node, we declare a dummy
        
        while (list1 !=null && list2 !=null)
        {
            if (list1.val<=list2.val) //comparision
            {
                tail.next=list1;
                list1=list1.next; //next node in list
            } 
            else
            {
                tail.next=list2;
                list2=list2.next;
            }
            tail=tail.next; //shifting tail to latest
        }
        tail.next=(list1 !=null) ? list1:list2;
        return dummy.next;//returns the whole list after dummy, our answer
    }
}