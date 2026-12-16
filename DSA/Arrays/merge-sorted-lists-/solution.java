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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode temp1=list1;
        ListNode temp2=list2;
        ListNode dummy=new ListNode(-1);
        if(list1==null)return list2;
        if(list2==null)return list1;
        ListNode curr=dummy;
        while(temp1!=null&&temp2!=null){
            if(temp1.val<temp2.val){
                curr.next=new ListNode(temp1.val);
                curr=curr.next;
                temp1=temp1.next;
            }
            else{
                curr.next=new ListNode(temp2.val);
                curr=curr.next;
                temp2=temp2.next;
            }
        }
        while(temp1!=null){
           curr.next=new ListNode(temp1.val);
                curr=curr.next;
                temp1=temp1.next;

        }
        while(temp2!=null){
             curr.next=new ListNode(temp2.val);
                curr=curr.next;
                temp2=temp2.next;

        }
        return dummy.next;

    }
}