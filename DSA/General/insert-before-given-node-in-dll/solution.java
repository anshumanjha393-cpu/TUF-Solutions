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
    public void insertBeforeGivenNode(ListNode node, int x) {
        // Your code goes here
        if(node.next==null){
            ListNode newnode=new ListNode(x,node.prev,node);
            node.prev.next=newnode;
            node.prev=newnode;
        }else{
            ListNode newnode=new ListNode(x,node.prev,node);
            node.prev.next=newnode;
            node.prev=newnode;

        }
    }
}