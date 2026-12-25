class LinkedListQueue {
     class ListNode{
        int data;
        ListNode next;
        ListNode(){data=0;next=null;}
        ListNode(int data){this.data=data;next=null;}
        ListNode(int data,ListNode next){this.data=data; this.next=next;}
    };
    ListNode start;
    ListNode end;
    public LinkedListQueue() {
        start=null;
        end=null;
        
    }

    public void push(int x) {
        ListNode newnode=new ListNode(x);
        if(start==null){
            start=end=newnode;
        }else{
            end.next=newnode;
            end=newnode;
        }
       
    }

    public int pop() {
        if(start==null) return -1;
        ListNode temp=start;
        start=start.next;
        return temp.data;
      
    }

    public int peek() {
        return start.data;
        
    }

    public boolean isEmpty() {
        if(start==null) return true;
        return false;
    }
}
