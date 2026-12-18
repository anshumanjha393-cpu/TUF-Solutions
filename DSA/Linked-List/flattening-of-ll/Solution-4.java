/*Definition for singly Linked List
class ListNode {
    int val;
    ListNode next;
    ListNode child;

    ListNode() {
        val = 0;
        next = null;
        child = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
        child = null;
    }

    ListNode(int data1, ListNode next1, ListNode next2) {
        val = data1;
        next = next1;
        child = next2;
    }
}
*/
class Solution {
    public ListNode flattenLinkedList(ListNode head) {
        return rec(head);

    }
    private ListNode merge2lists(ListNode l1,ListNode l2){
        ListNode dummy=new ListNode(-1);
        ListNode curr=dummy;
        while(l1!=null&&l2!=null){
            if(l1.val<l2.val){
                curr.child=new ListNode(l1.val);
                curr=curr.child;
                l1=l1.child;
            }
            else{
                curr.child=new ListNode(l2.val);
                curr=curr.child;
                l2=l2.child;
            }
            curr.next=null;
        }
        while(l1!=null){
            curr.child=new ListNode(l1.val);
            curr.next=null;
            curr=curr.child;
            l1=l1.child;
        }
         while(l2!=null){
            curr.child=new ListNode(l2.val);
            curr.next=null;
            curr=curr.child;
            l2=l2.child;
        }
        return dummy.child;
    }
    private ListNode rec(ListNode head){
        if(head==null||head.next==null) return head;
        ListNode newhead=rec(head.next);
        return merge2lists(head,newhead);
    }
}