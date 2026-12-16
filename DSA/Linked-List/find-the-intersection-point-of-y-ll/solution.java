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
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if(headA==null||headB==null) return null;
        ListNode temp1=headA;
        ListNode temp2=headB;
        while(temp1!=temp2){
            temp1=(temp1==null)?headB:temp1.next;
            temp2=(temp2==null)?headA:temp2.next;
        }
      
        
        return temp1;

    }
}
