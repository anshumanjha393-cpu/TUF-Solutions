class ArrayQueue {
    int start;
    int end;
    int currsize;
    int[] queue;
    public ArrayQueue() {
        start=end=-1;
        currsize=0;
        queue=new int[100];
        
    }

    public void push(int x) {
        if(currsize>=queue.length) return;
        if(currsize==0){
            start=0;
            end=0;
        }else{
            end=(end+1)%queue.length;
            
        }
        queue[end]=x;
        currsize++;
               
    }

    public int pop() {
        if(currsize==0) return 0;
            int elem=queue[start];
        if(currsize==1){
            start=end=-1;
        }else{
        
            start=(start+1)%queue.length;
        }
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
