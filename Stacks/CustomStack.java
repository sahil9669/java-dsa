package Stacks;

public class CustomStack {
    protected int[] data;
    private final static int DEFAULT_SIZE=10;
    
    private int top=-1;

    // public int SetTop(int set){
    //     return top=set;
    // }

    public CustomStack(){
        this(DEFAULT_SIZE);
    }

    public CustomStack(int size){
        this.data=new int[size];
    }

    public boolean isFull(){
        return top==data.length-1;
    }

    public boolean isEmpty(){
        return top==-1;
    }


    // Display the Elements on Stack
    public void display() throws Exception{
        if(isEmpty()){
            throw new Exception("Stack Underflow");
        }
        System.out.println("| TOP|");
        for(int i=top;i>=0;i--){
            System.out.println("| "+data[i]+" |");
        }
        System.out.println("------ ");
    }


    // Pushing an element onto the Stack
    public void push(int item){
        if(isFull()){
            System.out.println("Stack Overflow");
            return;
        }

        data[++top]=item;
    }

    // Popping an element element from Stack
    public int pop() throws Exception{
        if(isEmpty()){
            throw new Exception("Stack Underflow");
        }

        return data[top--];
    }

    // Display Top Element On Stack
    public int peek() throws Exception{
        if(isEmpty()){
            throw new Exception("Stack Underflow");
        }
        return data[top];
    }
}
