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
    public ListNode insertBeforeKthPosition(ListNode head, int x, int k) {
        // Your code goes here
        if(k==1){
            ListNode newnode=new ListNode(x,null,head);
            head.prev=newnode;
            return newnode;

        }ListNode temp=head;
        while(temp.next!=null&&k>1){
            temp=temp.next;
            k--;

        }
        
        ListNode newnode=new ListNode(x,temp.prev,temp);
        temp.prev.next=newnode;
        temp.prev=newnode;
        return head;
    }
}