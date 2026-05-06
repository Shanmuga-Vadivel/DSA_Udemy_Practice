package Pointer;

public class Non_Pointer_Example {
    public static void main(String[] args){
        int num1=11;
        int num2=num1;
        num1=22;
        System.out.println("Num1: "+num1);
        System.out.println("Num2: "+num2);
        //Here the values of num2 is not changed after we reassigned the values to num1 as 22
        //This is how the non pointer works
    }
}
