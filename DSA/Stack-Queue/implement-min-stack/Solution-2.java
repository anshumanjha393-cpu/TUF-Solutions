class MinStack {
    Stack<Integer> st;
    int min;

    public MinStack() {
        st=new Stack<>();
        min=Integer.MAX_VALUE;
        
    }

    public void push(int val) {
        if(st.isEmpty()){
            min=val;
            st.push(val);
        }else{
            if(val>min)st.push(val);
            else{
                st.push(2*val-min);
                min=val;
            }

        }
   
    }

    public void pop() {
        if(st.isEmpty()) return;
        int x=st.peek();
        st.pop();
        if(x<min){
            min=2*min-x;
        }

    }

    public int top() {
        int x=st.peek();
        if(min<x) return x;
        else return min;
    
    }

    public int getMin() {
        return min;
        
    }
}