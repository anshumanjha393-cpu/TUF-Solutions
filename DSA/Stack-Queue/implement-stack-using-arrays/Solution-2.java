class ArrayStack {
    int top;
    int[] stack;
    public ArrayStack() {
        top=-1;
        stack=new int[100];
        
    }

    public void push(int x) {
        top++;
        stack[top]=x;
       
    }

    public int pop() {
        if(top==-1) return -1;
        int elem=stack[top];
        top--;
        return elem;

      
    }

    public int top() {
        return stack[top];
        
    }

    public boolean isEmpty() {
    if(top==-1) return true;
    return false;
    }
}
