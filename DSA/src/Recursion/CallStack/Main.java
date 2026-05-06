package Recursion.CallStack;

public class Main {

    public static void methodThree(){
        System.out.println("Three");
    }

    public static void methodTwo() {
        methodThree();
        System.out.println("Two");
    }

    public static void methodOne() {
        methodTwo();
        System.out.println("One");
    }

    public static void main(String[] args) {
        //Debug this to see in the terminal, how stack and pop is happening for each method by using Step INTO function
        methodOne();
    }
}
