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
    public void deleteGivenNode(ListNode node) {
        // Your code goes here
        if(node==null) return;
        
        if(node.next==null){
            node.prev.next=null;
            node.prev=null;
        }else{
        node.prev.next=node.next;
        node.next.prev=node.prev;
        node.prev=null;
        node.next=null;}

    }
}