package LinkedList.RemoveFirst;

public class Main {
    public static void main(String[] args){
        LinkedList linkedList = new LinkedList(2);
        linkedList.append(3);
        linkedList.printList();
        // (2) Items - Returns 2nd Node which is the last node now
        System.out.println(linkedList.removeFirst().value);
        // (1) Item - Returns 1st Node which is the last node now
        System.out.println(linkedList.removeFirst().value);
        // (0) Items - Returns null
        System.out.println(linkedList.removeFirst());
    }
}
