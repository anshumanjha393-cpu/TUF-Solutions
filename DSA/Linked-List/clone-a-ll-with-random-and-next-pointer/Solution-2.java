/*Definition of singly linked list:
class ListNode {
    int val;
    ListNode next;
    ListNode random;

    ListNode() {
        val = 0;
        next = null;
        random = null;
    }

    ListNode(int val) {
        this.val = val;
        next = null;
        random = null;
    }

    ListNode(int val, ListNode next, ListNode random) {
        this.val = val;
        this.next = next;
        this.random = random;
    }
}
 */

class Solution {
    public ListNode copyRandomList(ListNode head) {
        //optimized approach
        ListNode temp=head;
        while(temp!=null){
            ListNode copynode =new ListNode(temp.val);
            copynode.next=temp.next;
            temp.next=copynode;
            temp=temp.next.next;
        }
        //random
        temp=head;
        while(temp!=null){
            ListNode copynode=temp.next;
            if(temp.random==null){
                copynode.random=null;
            }else{
                copynode.random=temp.random.next;
            }
            
            temp=temp.next.next;

        }
        //next;
        temp=head;

            ListNode dummy=new ListNode(-1);
            ListNode curr=dummy;
            while(temp!=null){
                curr.next=temp.next;
                temp.next=temp.next.next;
                curr=curr.next;
                temp=temp.next;
            
        }
        return dummy.next;

    }
}