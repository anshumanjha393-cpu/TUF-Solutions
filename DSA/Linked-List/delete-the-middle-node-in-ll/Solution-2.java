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
    public ListNode deleteMiddle(ListNode head) {
        if(head==null) return null;
        if(head.next==null) return null;

        int count=0;
        ListNode temp1=head;
        while(temp1!=null){
            count++;
            temp1=temp1.next;
        }
        if(count==2){
            head.next=null;
            return head;
        }
        int k=count/2;
        ListNode temp=head;
        while(k>1){
            temp=temp.next;
            k--;

        }
        ListNode del=temp.next;
        temp.next=temp.next.next;
        del.next=null;
        return head;

    }
}