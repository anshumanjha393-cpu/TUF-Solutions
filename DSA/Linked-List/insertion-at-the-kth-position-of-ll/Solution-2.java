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
    public ListNode insertAtKthPosition(ListNode head, int x, int k) {
        //YOUR CODE GOES HERE
        if(k==1){
        

            return new ListNode(x,head);
            
        }else{
            ListNode temp=head;
            k--;
            while(k>1&&temp!=null&&temp.next!=null){
                temp=temp.next;
                k--;
            }
            ListNode tail=new ListNode(x,temp.next);
            temp.next=tail;
        }
        return head;
    }
}