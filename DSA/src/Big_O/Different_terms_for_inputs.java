package Big_O;

public class Different_terms_for_inputs {
    public static void main(String[] args){
        printItems(5,10);
        multiplyItems(5,10);
    }

    public static void printItems(int a, int b){
        for(int i=0;i<a;i++){
            System.out.println("I :"+i);
        }
        for(int j=0;j<b;j++){
            System.out.println("J: "+j);
        }
        //Here we can't say O(n+n)=O(2n) and then drop constant to say O(n) because "a" and "b" doesn't needs
        //to be a equal number
        //This should be termed in different terms as O(a+b)
    }

    public static void multiplyItems(int a,int b){
        for(int i=0;i<a;i++){
            for(int j=0;j<b;j++){
                System.out.println(i+" "+j);
            }
        }
        //Here as well same like above method, but instead we call this as O(a*b) since we have nested for loop
    }
}
