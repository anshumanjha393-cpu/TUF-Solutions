class Solution {
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        // 1. Collect all odd-indexed nodes (1st, 3rd, 5th...)
        ListNode temp1 = head;
        while (temp1 != null) {
            curr.next = new ListNode(temp1.data);
            curr = curr.next;
            temp1 = (temp1.next != null) ? temp1.next.next : null;
        }

        // 2. Collect all even-indexed nodes (2nd, 4th, 6th...)
        ListNode temp2 = head.next;
        while (temp2 != null) {
            curr.next = new ListNode(temp2.data);
            curr = curr.next;
            temp2 = (temp2.next != null) ? temp2.next.next : null;
        }

        return dummy.next;
    }
}