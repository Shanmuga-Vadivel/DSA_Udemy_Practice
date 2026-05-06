package Classes;

public class Main {

    public static void main(String[] args){
        Cookie one = new Cookie("Green");
        Cookie two = new Cookie("Blue");
        System.out.println(one.getColor());
        System.out.println(two.getColor());
        one.setColor("Yellow");
        System.out.println(one.getColor());
    }
}
