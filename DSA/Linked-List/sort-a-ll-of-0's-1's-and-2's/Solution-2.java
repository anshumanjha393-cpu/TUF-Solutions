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
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        ListNode temp1 = head;
        while (temp1 != null) {
            if (temp1.data == 0) {
                curr.next = new ListNode(temp1.data);
                curr = curr.next;
            }
            temp1 = temp1.next;
        }

        ListNode temp2 = head;
        while (temp2 != null) {
            if (temp2.data == 1) {
                curr.next = new ListNode(temp2.data);
                curr = curr.next;
            }
            temp2 = temp2.next;
        }

        ListNode temp3 = head;
        while (temp3 != null) {
            if (temp3.data == 2) {
                curr.next = new ListNode(temp3.data);
                curr = curr.next;
            }
            temp3 = temp3.next;
        }

        return dummy.next;
    }
}