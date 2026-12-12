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
    public ListNode deleteKthNode(ListNode head, int k) {
        // Your code goes here
        if(head==null) return null;
        if(k==0) return head;
        if(k==1) return head.next;
        ListNode temp=head;
        k--;
        while(temp.next!=null&&k>1){
            temp=temp.next;
            k--;


        }
        temp.next=temp.next.next;
        return head;
    }
}