class ArrayStack {
    private int top;
    private int[] stack;
    public ArrayStack(){
        stack=new int[100];
        top=-1;
        
    }

    public void push(int x) {
        if(top>stack.length) return;
        top++;
        stack[top]=x;
       
    }

    public int pop() {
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
