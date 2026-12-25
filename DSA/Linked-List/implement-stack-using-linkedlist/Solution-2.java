class LinkedListStack {
    class ListNode{
        int data;
        ListNode next;
        ListNode(){data=0;next=null;}
        ListNode(int data){this.data=data;next=null;}
        ListNode(int data,ListNode next){this.data=data; this.next=next;}
    };
    ListNode top;
    public LinkedListStack() {
        top=null;
        
    }

    public void push(int x) {
        ListNode newnode=new ListNode(x);
        newnode.next=top;
        top=newnode;
       
    }

    public int pop() {
        ListNode temp=top;
        top=top.next;
        return temp.data;
      
    }

    public int top() {
        return top.data;
        
    }

    public boolean isEmpty() {
        if(top==null) return true;
        return false;
    }
}
