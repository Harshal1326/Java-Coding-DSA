package Stack;

public class CustomStack{
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;
    int ptr = -1;

    public CustomStack(){
        this(DEFAULT_SIZE);
    }

    public CustomStack(int size){
        this.data = new int[size];
    }

    public boolean push(int item){
        if(isFull()){
            System.out.println("Stack is Full !!!");
            return false;
        }
        ptr++;
        data[ptr] = item;
        return true;
    }

    public int pop() throws StackException{
        if(isEmpty()){
            throw new StackException("Cannpt find empty stack");
        }
        return data[ptr--];
    }

    public int peek() throws StackException{
        if(isEmpty()){
            throw new StackException("cannot peak empty stack");
        }
        return data[ptr];
    }

    public boolean isFull(){     // public for DynamicStack
        return ptr == data.length - 1; //ptr at last index
    }

    public boolean isEmpty(){    // public for DynamicStack
        return ptr == -1;
    }
}