package Recursion.BinarySearchTree.Insert;

public class Main {

    public static void main(String[] args) {
        rBST_Contains myBST = new rBST_Contains();

        myBST.rInsert(2);
        myBST.rInsert(1);
        myBST.rInsert(3);

        System.out.println("\nRoot: " +myBST.root.value);
        System.out.println("\nRoot->Left: "+ myBST.root.left.value);
        System.out.println("\nRoot->Right: "+ myBST.root.right.value);
    }
}
