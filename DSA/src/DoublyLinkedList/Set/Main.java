package DoublyLinkedList.Set;

public class Main {
    public static void main(String[] args){
        DoublyLinkedList dLL = new DoublyLinkedList(2);
        dLL.prepend(1);
        dLL.append(3);
        dLL.append(4);
        dLL.append(5);
        dLL.printList();
        System.out.println("Value");
        dLL.set(0,9);
        dLL.printList();
    }
}
