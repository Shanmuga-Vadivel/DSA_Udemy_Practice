package Recursion.BinarySearchTree.Contains;

public class Main {

    public static void main(String[] args) {
        rBST_Contains myBST = new rBST_Contains();

        myBST.insert(47);
        myBST.insert(21);
        myBST.insert(76);
        myBST.insert(18);
        myBST.insert(27);
        myBST.insert(52);
        myBST.insert(82);

        System.out.println("\nBST Contains 27: ");
        System.out.println(myBST.rContains(27));

        System.out.println("\nBST Contains 17: ");
        System.out.println(myBST.rContains(17));
    }
}
