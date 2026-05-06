package Recursion.BinarySearchTree.DeleteNode;

public class Main {

    public static void main(String[] args) {
        rBST_Delete myBST = new rBST_Delete();

        /*myBST.rInsert(47);
        myBST.rInsert(21);
        myBST.rInsert(76);
        myBST.rInsert(18);
        myBST.rInsert(27);
        myBST.rInsert(52);
        myBST.rInsert(82);*/

        /*System.out.println("\nRoot: " +myBST.minValue(myBST.root));
        System.out.println("\nRoot->Left: "+ myBST.minValue(myBST.root.left));
        System.out.println("\nRoot->Right: "+ myBST.minValue(myBST.root.right));*/
        myBST.rInsert(2);
        myBST.rInsert(1);
        myBST.rInsert(3);

        System.out.println("\nRoot: " +myBST.root.value);
        System.out.println("\nRoot->Left: "+ myBST.root.left.value);
        System.out.println("\nRoot->Right: "+ myBST.root.right.value);

        myBST.deleteNode(3);
        System.out.println("\nRoot: " +myBST.root.value);
        System.out.println("\nRoot->Left: "+ myBST.root.left.value);
        System.out.println("\nRoot->Right: "+ myBST.root.right);


    }
}
