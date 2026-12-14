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
    public ListNode deleteKthElement(ListNode head, int k) {
        // Your code goes here
        if(k==0) return head;
        if(head==null||head.next==null) return null;
        if(k==1){
            ListNode temp=head.next;
            temp.prev=null;
            head.next=null;
            return temp;
        }
        ListNode temp=head;
        while(temp.next!=null&&k>1){
            temp=temp.next;
            k--;
        }
        if(temp.next==null){
            temp.prev.next=null;
            temp.prev=null;
            return head;
        }
        temp.prev.next=temp.next;
        temp.next.prev=temp.prev;
        temp.next=null;
        temp.prev=null;
        return head;

    }
}