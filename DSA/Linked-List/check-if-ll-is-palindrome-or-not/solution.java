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
    public boolean isPalindrome(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode prevnode=slow;
        ListNode currnode=slow.next;
        ListNode nextnode=slow.next;
        while(nextnode!=null){
            nextnode=nextnode.next;
            currnode.next=prevnode;
            prevnode=currnode;
            currnode=nextnode;
        }
        ListNode temp1=head;
        ListNode temp2=prevnode;
        while(temp2!=null&&temp1!=slow){
            if(temp1.val!=temp2.val) {
                return false;
            }
            else{
                temp1=temp1.next;
                temp2=temp2.next;
            }
        }
        return true;

    }
}