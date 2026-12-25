class ListNode {
    int data;
    ListNode next;

    ListNode(int x) {
        data = x;
        next = null;
    }

    ListNode(int x, ListNode next) {
        data = x;
        this.next = next;
    }
}

class LinkedListQueue {
    ListNode start;
    ListNode end;
    int size;

    public LinkedListQueue() {
        start = null;
        end = null;
        size = 0;
    }

    public void push(int x) {
        ListNode newnode = new ListNode(x);
        if (start == null) {
            start = newnode;
            end = newnode;
        } else {
            end.next = newnode;
            end = newnode;
        }
        size++;
    }

    public int pop() {
        if (start == null) {
            return -1;
        }
        ListNode temp = start;
        start = start.next;
        if (start == null) {
            end = null;
        }
        size--;
        return temp.data;
    }

    public int peek() {
        if (start == null) {
            return -1;
        }
        return start.data;
    }

    public boolean isEmpty() {
        if (start == null) {
            return true;
        }
        return false;
    }
}