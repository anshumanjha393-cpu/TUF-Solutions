class LinkedListStack {
   class ListNode{
    public int data;
    public ListNode next;
    ListNode() { data = 0; next = null; }
    ListNode(int x) { data = x; next = null; }
    ListNode(int x, ListNode next) { data = x; this.next = next; }
}
ListNode top;
int size;
    public LinkedListStack() {
        top=null;
        size=0;
        
        
    }

    public void push(int x) {
        ListNode newnode=new ListNode(x);
        newnode.next=top;
        top=newnode;
        size++;
       
    }

    public int pop() {
        ListNode temp=top;
        top=top.next;
        size--;
        return temp.data;
      
    }

    public int top() {
        return top.data;
        
    }

    public boolean isEmpty() {
        if(size==0) return true;
        return false;

    }
}
