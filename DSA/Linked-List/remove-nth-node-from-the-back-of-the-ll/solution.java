
/*Definition for Singly Linked List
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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int count=1;
        ListNode temp1=head;
        while(temp1.next!=null){
            count++;
            temp1=temp1.next;
        }
        int actual=count-n;
        if(actual==0){
            ListNode head2=head.next;
            head.next=null;
            return head2;
        }
        if(n==0)return head;
        if(n==1){
            ListNode tail=head;
            while(tail.next.next!=null){
                tail=tail.next;
        }
        tail.next=null;
        return head;
        
        }
        ListNode temp=head;
        while(temp.next!=null&&actual>1){
            temp=temp.next;
            actual--;
        }
        ListNode del=temp.next;
    temp.next=temp.next.next;
    del.next=null;
    return head;

    }
}