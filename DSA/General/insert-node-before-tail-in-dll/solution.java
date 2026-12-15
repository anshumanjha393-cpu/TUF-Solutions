/*
// Definition for a Node.
class ListNode {
    public int data;
    public ListNode prev;
    public ListNode next;
    public ListNode();
    public ListNode(int data);
    public ListNode(int data, ListNode prev, ListNode next);
};
*/

class Solution {
    public ListNode insertBeforeTail(ListNode head, int x) {
        // Your code goes here
        ListNode temp=head;
        if(head.next==null){
            ListNode newnode=new ListNode(x,null,head);
            head.prev=newnode;
            return newnode;
        }
        while(temp.next.next!=null){
            temp=temp.next;
        }
        ListNode newnode=new ListNode(x,temp,temp.next);
        temp.next.prev=newnode;
        temp.next=newnode;
        return head;

    }
}
