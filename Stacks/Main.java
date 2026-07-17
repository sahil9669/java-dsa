package Stacks;

public class Main {
    public static void main(String[] args) throws Exception {

        // Custom Stack Implementation
        CustomStack stack = new CustomStack(5);

        stack.push(23);
        stack.push(12);
        stack.push(45);
        stack.push(99);
        stack.push(33);
        

        stack.display();

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        
        stack.display();

        // Dynamic Stack Implementation
        CustomStack stack2 = new DynamicStack(5);
        stack2.push(23);
        stack2.push(12);
        stack2.push(45);
        stack2.push(99);
        stack2.push(33);
        stack2.push(43);
        stack2.push(93);

        stack2.pop();
        stack2.pop();
        stack2.pop();
        stack2.display();


    }
}
