class QueueStack {
        Queue<Integer> q;
    public QueueStack() {
        q=new LinkedList<>();
        
    }

  public void push(int x) {
    int s = q.size();
    q.offer(x);
    for (int i = 0; i < s; i++) {
        q.offer(q.poll());
    }
}

public int pop() {
    return q.poll();
}

public int top() {
    return q.peek();
}

    public boolean isEmpty() {
        return q.isEmpty();
    }
}
