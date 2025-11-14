package Practice.Stack;

// Last In Fist Out
// First In Last Out


public class Main {
    public static void main(String[] args) throws StackException {
        CustomStack stack = new CustomStack(5);
        stack.push(5);
        stack.push(7);
        stack.push(8);
        stack.push(13);
        stack.push(21);

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
    }
}
