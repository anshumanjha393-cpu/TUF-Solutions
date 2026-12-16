/*
class ListNode {
    int data;
    ListNode prev, next;
    ListNode(int val) {
        this.data = val;
        this.prev = null;
        this.next = null;
    }
}
*/

class Solution {
    public ListNode reverseDLL(ListNode head) {
        // Your code goes here
        if(head==null||head.next==null) return head;
        ListNode prevnode=null;
        ListNode currnode=head;
        ListNode nextnode=head;
        while(nextnode!=null){
            nextnode=nextnode.next;
            currnode.next=prevnode;
            currnode.prev=nextnode;
            prevnode=currnode;
            currnode=nextnode;
        }
        return prevnode;
    }
}
