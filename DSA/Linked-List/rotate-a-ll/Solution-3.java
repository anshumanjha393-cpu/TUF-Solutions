/*Definition of singly linked list:
class ListNode {
    int val;
    ListNode next;

    ListNode() {
        val = 0;
        next = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
    }

    ListNode(int data1, ListNode next1) {
        val = data1;
        next = next1;
    }
}
 */

class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null||head.next==null)return head;
        ListNode tail=head;
        int length=1;
        while(tail.next!=null){
            length++;
            tail=tail.next;
        }
        if(k%length==0) return head;
        int a_k=k%length;
        int node_to_reach=length-a_k;
        ListNode temp=head;
        while(node_to_reach>1){
            temp=temp.next;
            node_to_reach--;
            
        }
        ListNode newhead=temp.next;
        tail.next=head;
        temp.next=null;
        return newhead;

    }
}