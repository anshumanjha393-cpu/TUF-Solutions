/*
Definition of singly linked list:
class ListNode{
    public int data;
    public ListNode next;
    ListNode() { data = 0; next = null; }
    ListNode(int x) { data = x; next = null; }
    ListNode(int x, ListNode next) { data = x; this.next = next; }
}
*/

class Solution {
    public ListNode insertBeforeX(ListNode head, int x, int val) {
        //YOUR CODE GOES HER
        if(head==null) return null;
        if(head.data==x){
            return new ListNode(val,head);
        }
        ListNode temp=head;
        while(temp.next!=null&&temp.next.data!=x){
            temp=temp.next;
        }
        if(temp.next!=null){
            ListNode newnode=new ListNode(val,temp.next);
            temp.next =newnode;
        }
        return head;
        
    }
}