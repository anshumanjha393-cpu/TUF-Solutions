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
        if(head==null) return null;
        ListNode temp=head;
        List<Integer> ans=new ArrayList<>();
        while(temp!=null){
            ans.add(temp.val);
            ListNode curr=temp.child;
            while(curr!=null){
                ans.add(curr.val);
                curr=curr.child;
            }
            temp=temp.next;
            
        }
        Collections.sort(ans);
        ListNode dummy=new ListNode(-1);
        ListNode curr=dummy;
        int i=0;
        while(i<ans.size()){
            curr.child= new ListNode(ans.get(i));
            curr=curr.child;
            i++;
        }
        return dummy.child;

    }
}