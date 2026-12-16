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
    public ListNode sortList(ListNode head) {
        ListNode temp=head;
        List<Integer> ans=new ArrayList<>();
        if(head==null||head.next==null) return head;
        while(temp!=null){
            ans.add(temp.val);
            temp=temp.next;
        }
        Collections.sort(ans);
        ListNode dummy=new ListNode(-1);
        ListNode curr=dummy;
        int i=0;
        while(i<ans.size()){
            curr.next=new ListNode(ans.get(i));
            curr=curr.next;
            i++;

        }
        return dummy.next;

    }
}