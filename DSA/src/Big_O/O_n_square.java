package Big_O;

public class O_n_square {
    public static void main(String[] args){
        printItems(10);
    }

    public static void printItems(int n){
        for(int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                System.out.println(i+" "+j);
            }
        }
        //Here loop is nested into another loop so n*n=n2(n square) since it prints 10*10=100
    }
}
