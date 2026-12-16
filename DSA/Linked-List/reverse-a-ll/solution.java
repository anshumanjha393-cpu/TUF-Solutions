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
    public ListNode reverseList(ListNode head) {
        ListNode currnode=head;
        ListNode nextnode=head;
        ListNode prevnode=null;
        while(nextnode!=null){
            nextnode=nextnode.next;
            currnode.next=prevnode;
            prevnode=currnode;
            currnode=nextnode;

        }
        return prevnode;



        
    }
}