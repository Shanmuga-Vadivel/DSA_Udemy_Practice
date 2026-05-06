package DoublyLinkedList.RemoveFirst;

public class Main {
    public static void main(String[] args){
        DoublyLinkedList dLL = new DoublyLinkedList(2);
        dLL.prepend(3);
        dLL.append(1);
        dLL.printList();
        System.out.println("Removed Value is: "+dLL.removeFirst().value);
        System.out.println("Removed Value is: "+dLL.removeFirst().value);
        System.out.println("Removed Value is: "+dLL.removeFirst().value);
        System.out.println("Removed Value is: "+dLL.removeFirst());
    }
}
