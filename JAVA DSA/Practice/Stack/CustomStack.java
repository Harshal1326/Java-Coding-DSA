package Practice.Stack;

public class CustomStack { 
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;
    int ptr = -1;
    
    public CustomStack(){
        this(DEFAULT_SIZE);
    }

    public CustomStack(int data){
        this.data = new int[5];
    }

    public boolean push(int item){
        if(isFull()){
            System.out.println("Stack is full");
            return false;
        }
        ptr++;
        data[ptr] = item;
        return true;
    }

    public int pop() throws StackException{
        if(isEmpty()){
            throw new StackException("Stack is Empty");
        }
        return data[ptr--];
    }

    public int peek() throws StackException{
        if(isEmpty()){
            throw new StackException("Stack is Empty");
        }
        return data[ptr];
    }



    private boolean isFull(){
        return ptr == data.length - 1;
    }

    private boolean isEmpty(){
        return ptr == -1;
    }
}
