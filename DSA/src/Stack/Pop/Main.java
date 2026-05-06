package Stack.Pop;

public class Main {

    public static void main(String[] args){
        Stack stack = new Stack(3);
        stack.push(2);
        stack.push(1);
        stack.pop();
        stack.printStack();
    }
}
