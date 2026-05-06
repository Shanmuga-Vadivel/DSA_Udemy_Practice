package Recursion.Factorial;

public class Factorial {

    public static int factorial(int myFac) {
        if (myFac == 1) return 1;
        return myFac* factorial(myFac-1);
    }

    public static void main(String[] args) {
        int myFac = factorial(4);
        System.out.println(myFac);
    }

}
