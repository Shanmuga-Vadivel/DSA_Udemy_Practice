package Big_O;

public class Drop_Non_Dominants {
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
        for(int k=0;k<n;k++){
            System.out.println(k);
        }
        //Here O(n)
        //So combining both will be O(n2 + n)
        //Here the dominant(largest number of operation is O(n2)) so we drop the non dominant O(n) and it will be
        //called as O(n2)
    }
}
