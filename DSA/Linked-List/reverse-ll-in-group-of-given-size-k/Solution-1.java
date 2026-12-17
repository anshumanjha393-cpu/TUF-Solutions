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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp=head;
        ListNode prevlast=null;
        while(temp!=null){
            ListNode kthnode=getkthnode(temp,k);
            if(kthnode==null){
                if(prevlast!=null){
                    prevlast.next=temp;
                }
                break;
            }
            ListNode nextnode=kthnode.next;
            kthnode.next=null;
            ListNode newhead=reverse(temp);//or kthhead;
            if(prevlast==null){
                head=newhead;;
            }else{
                prevlast.next=newhead;
            }
            prevlast=temp;
            temp=nextnode;
        }
        return head;

    }
    private static ListNode getkthnode(ListNode temp,int k){
        k--;
        while(temp!=null&&k>0){
            k--;
            temp=temp.next;
            
        }
        return temp;
    }
    private static ListNode reverse(ListNode temp){
        ListNode currnode=temp;
        ListNode nextnode=temp;
        ListNode prevnode=null;
        while(nextnode!=null){
            nextnode=nextnode.next;
            currnode.next=prevnode;
            prevnode=currnode;
            currnode=nextnode;
        }
        return prevnode;
    }
}