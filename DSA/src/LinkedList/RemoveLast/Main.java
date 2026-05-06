package LinkedList.RemoveLast;

public class Main {
    public static void main(String[] args){
        LinkedList linkedList = new LinkedList(1);
        linkedList.append(2);
        linkedList.printList();
        // (2) Items - Returns 2nd Node which is the last node now
        System.out.println(linkedList.removeLast().value);
        // (1) Item - Returns 1st Node which is the last node now
        System.out.println(linkedList.removeLast().value);
        // (0) Items - Returns null
        System.out.println(linkedList.removeLast());
    }
}
