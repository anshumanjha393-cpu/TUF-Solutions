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
        //map approach
        ListNode temp=head;
        HashMap<ListNode,ListNode> map=new HashMap<>();
        while(temp!=null){
            ListNode newnode=new ListNode(temp.val);
            map.put(temp,newnode);
            temp=temp.next;
        }
        temp=head;
        while(temp!=null){
            ListNode copynode=map.get(temp);
            copynode.next=map.get(temp.next);
            copynode.random=map.get(temp.random);
            temp=temp.next;
        }
        return map.get(head);

    }
}