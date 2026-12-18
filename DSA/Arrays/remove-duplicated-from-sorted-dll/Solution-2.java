class Solution {
    public ListNode removeDuplicates(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode temp = head;
        ListNode tail = head.next;
        while (tail != null) {
            if (temp.val == tail.val) {
                while (tail != null && temp.val == tail.val) {
                    tail = tail.next;
                }
                temp.next = tail;
                if (tail != null) {
                    tail.prev = temp;
                }
                temp = tail;
                if (tail != null) {
                    tail = tail.next;
                }
            } else {
                temp = tail;
                tail = tail.next;
            }
        }
        return head;
    }
}