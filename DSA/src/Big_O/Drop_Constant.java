package Big_O;

public class Drop_Constant {

    public static void printItems(int n){
        for (int i=0;i<n;i++){
            System.out.println(i);
        }
        for(int j=0;j<n;j++){
            System.out.println(j);
        }
        //Here O(n+n=2n) we drop the constant "2" to simplify and it was known as O(n)
    }
}
