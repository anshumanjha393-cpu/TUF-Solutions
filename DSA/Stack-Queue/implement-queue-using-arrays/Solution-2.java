class ArrayQueue {
    int currsize;
    int start;
    int end;
    int[] queue;
    public ArrayQueue() {
        currsize=0;
        start=-1;
        end=-1;
        queue=new int[100];
        
    }

    public void push(int x) {
        if(currsize==0){
            start=end=0;
        }else{
            end=(end+1)%queue.length;
        }
        queue[end]=x;
        currsize++;
       
    }

    public int pop() {
        if(currsize==0){
            return -1;

        }
        int elem=queue[start];
        start=(start+1)%queue.length;
        currsize--;
        return elem;
      
    }

    public int peek() {
        return queue[start];
        
    }

    public boolean isEmpty() {
        if(currsize==0) return true;
        return false;
    }
}
