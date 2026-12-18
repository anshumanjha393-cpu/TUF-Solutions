/*Definition of doubly linked list:
class ListNode {
    int val;
    ListNode next;
    ListNode prev;

    ListNode() {
        val = 0;
        next = null;
        prev = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
        prev = null;
    }

    ListNode(int data1, ListNode next1, ListNode prev1) {
        val = data1;
        next = next1;
        prev = prev1;
    }
}
 */

class Solution {
    public ListNode deleteAllOccurrences(ListNode head, int target) {
        if(head==null)return null;

        while(head!=null&&head.val==target){
            head=head.next;
            if(head!=null){
                head.prev=null;
            }
        }
        if(head==null) return null;
        ListNode temp=head;
        ListNode tail=head.next;
        while(tail!=null){
            if(tail.val==target){
                temp.next=tail.next;
                if(tail.next!=null){
                    tail.next.prev=temp;
                }
                tail=tail.next;

            }else{
                temp=tail;
                tail=tail.next;
            }
        }
        return head;

    }
}
