class MinStack {
    Stack<Integer> s;
    Stack<Integer> min_s;

    public MinStack() {
        s = new Stack<>();
        min_s = new Stack<>();
    }

    public void push(int x) {
        s.push(x);
        if (min_s.isEmpty()) {
            min_s.push(x);
        } else {
            if (x <= min_s.peek()) {
                min_s.push(x);
            }
        }
    }

    public void pop() {
        int elem = s.pop();
        if (!min_s.isEmpty() && min_s.peek().equals(elem)) {
            min_s.pop();
        }
    }

    public int top() {
        return s.peek();
    }

    public int getMin() {
        return min_s.peek();
    }
}